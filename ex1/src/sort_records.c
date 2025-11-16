#include "../include/sort.h"
#include <ctype.h>
#include <stddef.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

#define BATCH_SIZE 1000000

typedef struct
{
    int id;
    char field1[1024];
    int field2;
    float field3;
    char field3_str[32];
} Record;

void parse_field1(char *source, char *dest)
{
    int i = 0;
    while (source[i] != ',' && source[i] != '\0' && source[i] != '\n' && source[i] != '\r')
    {
        dest[i] = source[i];
        i++;
    }
    dest[i] = '\0';
}

void parse_field3(const char *source, float *result, char *str_result)
{
    const char *start = source;
    for (int i = 0; i < 3; i++)
    {
        start = strchr(start + 1, ',');
        if (!start)
            return;
    }
    start++;
    while (*start && isspace(*start))
        start++;
    int i = 0;
    while (start[i] && start[i] != '\n' && start[i] != '\r' && start[i] != ',')
    {
        str_result[i] = start[i];
        i++;
    }
    while (i > 0 && isspace(str_result[i - 1]))
        i--;
    str_result[i] = '\0';
    *result = strtof(str_result, NULL);
}

int compare_field1(const void *a, const void *b)
{
    return strcmp(((Record *)a)->field1, ((Record *)b)->field1);
}

int compare_field2(const void *a, const void *b)
{
    return ((Record *)a)->field2 - ((Record *)b)->field2;
}

int compare_field3(const void *a, const void *b)
{
    float f1 = ((Record *)a)->field3, f2 = ((Record *)b)->field3;
    return (f1 > f2) - (f1 < f2);
}

void process_batch(Record *records, size_t record_count, FILE *outfile, size_t field, size_t algo, double *write_time)
{
    int (*compare)(const void *, const void *);
    switch (field)
    {
    case 1:
        compare = compare_field1;
        break;
    case 2:
        compare = compare_field2;
        break;
    case 3:
        compare = compare_field3;
        break;
    default:
        return;
    }

    if (algo == 1)
        merge_sort(records, record_count, sizeof(Record), compare);
    else
        quick_sort(records, record_count, sizeof(Record), compare);

    clock_t start_write = clock();
    for (size_t i = 0; i < record_count; i++)
    {
        fprintf(outfile, "%d,%s,%d,%s\n", records[i].id, records[i].field1, records[i].field2, records[i].field3_str);
    }
    *write_time += (double)(clock() - start_write) / CLOCKS_PER_SEC;
}

void sort_records(FILE *infile, FILE *outfile, size_t field, size_t algo)
{
    printf("\nSelected algorithm: %s\n", (algo == 1) ? "Merge Sort" : "Quick Sort");
    printf("Selected field: %zu\n\n", field);

    clock_t start_total = clock();
    clock_t start_read = clock();

    char line[1024];
    Record *records = malloc(BATCH_SIZE * sizeof(Record));
    if (!records)
    {
        printf("Memory allocation failed\n");
        return;
    }

    size_t record_count = 0;
    double write_time = 0.0;

    while (fgets(line, sizeof(line), infile))
    {
        if (record_count >= BATCH_SIZE)
        {
            process_batch(records, record_count, outfile, field, algo, &write_time);
            record_count = 0;
        }

        size_t len = strlen(line);
        if (len > 0 && (line[len - 1] == '\n' || line[len - 1] == '\r'))
            line[len - 1] = '\0';

        if (sscanf(line, "%d,%*[^,],%d", &records[record_count].id, &records[record_count].field2) == 2)
        {
            char *first_comma = strchr(line, ',');
            if (first_comma)
            {
                parse_field1(first_comma + 1, records[record_count].field1);
                parse_field3(line, &records[record_count].field3, records[record_count].field3_str);
                record_count++;
            }
        }
    }
    clock_t end_read = clock();

    clock_t start_sort = clock();
    if (record_count > 0)
        process_batch(records, record_count, outfile, field, algo, &write_time);
    clock_t end_sort = clock();
    clock_t end_total = clock();

    printf("\nPerformance Summary:\n");
    printf("Total read time: %.3f seconds\n", (double)(end_read - start_read) / CLOCKS_PER_SEC);
    printf("Total sort time: %.3f seconds\n", (double)(end_sort - start_sort) / CLOCKS_PER_SEC);
    printf("Total write time: %.3f seconds\n", write_time);
    printf("Total processing time: %.3f seconds\n", (double)(end_total - start_total) / CLOCKS_PER_SEC);

    free(records);
}

int main(int argc, char *argv[])
{
    if (argc != 5)
    {
        printf("Usage: %s <input_file> <output_file> <field> <algorithm>\n", argv[0]);
        return EXIT_FAILURE;
    }

    FILE *infile = fopen(argv[1], "r");
    FILE *outfile = fopen(argv[2], "w");
    if (!infile || !outfile)
    {
        perror("Error opening files");
        return EXIT_FAILURE;
    }

    sort_records(infile, outfile, atoi(argv[3]), atoi(argv[4]));
    fclose(infile);
    fclose(outfile);
    printf("Sorting completed. Results saved in %s\n", argv[2]);

    return EXIT_SUCCESS;
}
