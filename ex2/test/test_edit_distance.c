#include "unity.h"
#include "../include/edit_distance.h"

void setUp(void)
{
    // This function runs before each test
    // No setup needed for these tests
}

void tearDown(void)
{
    // This function runs after each test
    // No teardown needed for these tests
}

void test_edit_distance_base_equal_strings(void)
{
    // Test case 1: stringhe uguali
    TEST_ASSERT_EQUAL_INT(0, edit_distance("pioppo", "pioppo"));
}

void test_edit_distance_base_one_deletion(void)
{
    // Test case 2: una cancellazione
    TEST_ASSERT_EQUAL_INT(1, edit_distance("casa", "cassa"));
}

void test_edit_distance_base_one_deletion_one_insertion(void)
{
    // Test case 3: una cancellazione + un inserimento
    TEST_ASSERT_EQUAL_INT(2, edit_distance("casa", "cara"));
}

void test_edit_distance_base_two_insertions(void)
{
    // Test case 4: due inserimenti
    TEST_ASSERT_EQUAL_INT(2, edit_distance("vinaio", "vino"));
}

void test_edit_distance_base_three_deletions_one_insertion(void)
{
    // Test case 5: tre cancellazioni + un inserimento
    TEST_ASSERT_EQUAL_INT(4, edit_distance("tassa", "passato"));
}

void test_edit_distance_dyn_equal_strings(void)
{
    // Test case 1: stringhe uguali
    TEST_ASSERT_EQUAL_INT(0, edit_distance_dyn("pioppo", "pioppo"));
}

void test_edit_distance_dyn_one_deletion(void)
{
    // Test case 2: una cancellazione
    TEST_ASSERT_EQUAL_INT(1, edit_distance_dyn("casa", "cassa"));
}

void test_edit_distance_dyn_one_deletion_one_insertion(void)
{
    // Test case 3: una cancellazione + un inserimento
    TEST_ASSERT_EQUAL_INT(2, edit_distance_dyn("casa", "cara"));
}

void test_edit_distance_dyn_two_insertions(void)
{
    // Test case 4: due inserimenti
    TEST_ASSERT_EQUAL_INT(2, edit_distance_dyn("vinaio", "vino"));
}

void test_edit_distance_dyn_three_deletions_one_insertion(void)
{
    // Test case 5: tre cancellazioni + un inserimento
    TEST_ASSERT_EQUAL_INT(4, edit_distance_dyn("tassa", "passato"));
}

int main(void)
{
    UNITY_BEGIN();

    // Run tests for basic edit distance
    RUN_TEST(test_edit_distance_base_equal_strings);
    RUN_TEST(test_edit_distance_base_one_deletion);
    RUN_TEST(test_edit_distance_base_one_deletion_one_insertion);
    RUN_TEST(test_edit_distance_base_two_insertions);
    RUN_TEST(test_edit_distance_base_three_deletions_one_insertion);

    // Run tests for dynamic programming edit distance
    RUN_TEST(test_edit_distance_dyn_equal_strings);
    RUN_TEST(test_edit_distance_dyn_one_deletion);
    RUN_TEST(test_edit_distance_dyn_one_deletion_one_insertion);
    RUN_TEST(test_edit_distance_dyn_two_insertions);
    RUN_TEST(test_edit_distance_dyn_three_deletions_one_insertion);

    return UNITY_END();
}
