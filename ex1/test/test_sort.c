#include "unity.h"
#include "../include/sort.h"

void setUp(void) {}
void tearDown(void) {}

// Funzione di confronto per interi
int compare_ints(const void *a, const void *b)
{
    return (*(int *)a - *(int *)b);
}

void test_merge_sort_integers(void)
{
    int arr[] = {64, 34, 25, 12, 22, 11, 90};
    int expected[] = {11, 12, 22, 25, 34, 64, 90};
    int size = sizeof(arr) / sizeof(arr[0]);

    merge_sort(arr, size, sizeof(int), compare_ints);

    TEST_ASSERT_EQUAL_INT_ARRAY(expected, arr, size);
}

void test_quick_sort_integers(void)
{
    int arr[] = {64, 34, 25, 12, 22, 11, 90};
    int expected[] = {11, 12, 22, 25, 34, 64, 90};
    int size = sizeof(arr) / sizeof(arr[0]);

    quick_sort(arr, size, sizeof(int), compare_ints);

    TEST_ASSERT_EQUAL_INT_ARRAY(expected, arr, size);
}

void test_empty_array(void)
{
    int arr[] = {};
    int size = 0;

    merge_sort(arr, size, sizeof(int), compare_ints);
    quick_sort(arr, size, sizeof(int), compare_ints);
    TEST_ASSERT_TRUE(1);
}

void test_single_element(void)
{
    int arr[] = {42};
    int expected[] = {42};
    int size = 1;

    merge_sort(arr, size, sizeof(int), compare_ints);
    TEST_ASSERT_EQUAL_INT_ARRAY(expected, arr, size);

    arr[0] = 42;
    quick_sort(arr, size, sizeof(int), compare_ints);
    TEST_ASSERT_EQUAL_INT_ARRAY(expected, arr, size);
}

int main(void)
{
    UNITY_BEGIN();
    RUN_TEST(test_merge_sort_integers);
    RUN_TEST(test_quick_sort_integers);
    RUN_TEST(test_empty_array);
    RUN_TEST(test_single_element);
    return UNITY_END();
}