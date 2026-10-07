package com.vinod.interview.runner;

import com.vinod.interview.streams.StreamLevel1Basics;
import com.vinod.interview.streams.StreamLevel2Intermediate;
import com.vinod.interview.streams.StreamLevel3Advanced;

public class ApplicationRunner {
    public static void main(String[] args) {

        System.out.println("Java Interview Mastery Repository");

        StreamLevel1Basics streamLevel1Basics = new StreamLevel1Basics();

        // 001 - 010
        streamLevel1Basics.problem001_findAllEvenNumbers();
        streamLevel1Basics.problem002_findAllOddNumbers();
        streamLevel1Basics.problem003_countEvenNumbers();
        streamLevel1Basics.problem004_countOddNumbers();
        streamLevel1Basics.problem005_findMaximumNumber();
        streamLevel1Basics.problem006_findMinimumNumber();
        streamLevel1Basics.problem007_findAverage();
        streamLevel1Basics.problem008_findSum();
        streamLevel1Basics.problem009_squareEveryNumber();
        streamLevel1Basics.problem010_cubeEveryNumber();

        // 011 - 020
        streamLevel1Basics.problem011_removeDuplicates();
        streamLevel1Basics.problem012_sortAscending();
        streamLevel1Basics.problem013_sortDescending();
        streamLevel1Basics.problem014_findFirstElement();
        streamLevel1Basics.problem015_findFirstEvenNumber();
        streamLevel1Basics.problem016_findFirstOddNumber();
        streamLevel1Basics.problem017_findAnyElement();
        streamLevel1Basics.problem018_convertStringsToUppercase();
        streamLevel1Basics.problem019_convertStringsToLowercase();
        streamLevel1Basics.problem020_findStringLengths();

        // 021 - 030
        streamLevel1Basics.problem021_countLongStrings();
        streamLevel1Basics.problem022_findLongestString();
        streamLevel1Basics.problem023_findShortestString();
        streamLevel1Basics.problem024_joinStringsWithComma();
        streamLevel1Basics.problem025_checkAllPositive();
        streamLevel1Basics.problem026_checkAnyNegative();
        streamLevel1Basics.problem027_checkNoneNull();
        streamLevel1Basics.problem028_countOccurrences();
        streamLevel1Basics.problem029_findDuplicateNumbers();
        streamLevel1Basics.problem030_findUniqueNumbers();


        StreamLevel2Intermediate streamLevel2Intermediate = new StreamLevel2Intermediate();

        // 031 - 040
        streamLevel2Intermediate.problem031_findEmployeeHighestSalary();
        streamLevel2Intermediate.problem032_findEmployeeLowestSalary();
        streamLevel2Intermediate.problem033_findAverageSalary();
        streamLevel2Intermediate.problem034_countEmployees();
        streamLevel2Intermediate.problem035_findEmployeesGT50000();
        streamLevel2Intermediate.problem036_findEmployeesFromIT();
        streamLevel2Intermediate.problem037_getEmployeeNames();
        streamLevel2Intermediate.problem038_sortEmployeesBySalary();
        streamLevel2Intermediate.problem039_sortEmployeesByAge();
        streamLevel2Intermediate.problem040_sortEmployeesByDepartment();

        // 041 - 050
        streamLevel2Intermediate.problem041_sortDepartmentThenSalary();
        streamLevel2Intermediate.problem042_findYoungestEmployee();
        streamLevel2Intermediate.problem043_findOldestEmployee();
        streamLevel2Intermediate.problem044_findTop3HighestSalaries();
        streamLevel2Intermediate.problem045_findBottom3Salaries();
        streamLevel2Intermediate.problem046_findSecondHighestSalary();
        streamLevel2Intermediate.problem047_findThirdHighestSalary();
        streamLevel2Intermediate.problem048_findNthHighestSalary();
        streamLevel2Intermediate.problem049_countEmployeesPerDepartment();
        streamLevel2Intermediate.problem050_groupEmployeesByDepartment();

        // 051 - 060
        streamLevel2Intermediate.problem051_groupEmployeesByAge();
        streamLevel2Intermediate.problem052_groupEmployeesBySalaryRange();
        streamLevel2Intermediate.problem053_partitionBySalary();
        streamLevel2Intermediate.problem054_partitionByAge();
        streamLevel2Intermediate.problem055_employeeNamesPerDepartment();
        streamLevel2Intermediate.problem056_departmentWiseSalarySum();
        streamLevel2Intermediate.problem057_departmentWiseAverageSalary();
        streamLevel2Intermediate.problem058_departmentWiseMaxSalary();
        streamLevel2Intermediate.problem059_departmentWiseMinSalary();
        streamLevel2Intermediate.problem060_departmentHighestEmployeeCount();

        // 061 - 070
        streamLevel2Intermediate.problem061_flattenNestedList();
        streamLevel2Intermediate.problem062_flattenEmployeeSkills();
        streamLevel2Intermediate.problem063_distinctSkills();
        streamLevel2Intermediate.problem064_sortedSkills();
        streamLevel2Intermediate.problem065_countDistinctSkills();
        streamLevel2Intermediate.problem066_skillFrequency();
        streamLevel2Intermediate.problem067_mostCommonSkill();
        streamLevel2Intermediate.problem068_leastCommonSkill();
        streamLevel2Intermediate.problem069_employeesHavingJavaSkill();
        streamLevel2Intermediate.problem070_employeesHavingMultipleSkills();


        StreamLevel3Advanced streamLevel3Advanced = new StreamLevel3Advanced();

        // 071 - 080
        streamLevel3Advanced.problem071_frequencyMapNumbers();
        streamLevel3Advanced.problem072_frequencyMapWords();
        streamLevel3Advanced.problem073_frequencyMapCharacters();
        streamLevel3Advanced.problem074_firstNonRepeatedCharacter();
        streamLevel3Advanced.problem075_firstRepeatedCharacter();
        streamLevel3Advanced.problem076_mostRepeatedCharacter();
        streamLevel3Advanced.problem077_mostRepeatedWord();
        streamLevel3Advanced.problem078_leastRepeatedWord();
        streamLevel3Advanced.problem079_findDuplicatesInStringList();
        streamLevel3Advanced.problem080_findDuplicateCharacters();

// 081 - 090
        streamLevel3Advanced.problem081_countVowels();
        streamLevel3Advanced.problem082_countConsonants();
        streamLevel3Advanced.problem083_groupStringsByLength();
        streamLevel3Advanced.problem084_groupAnagrams();
        streamLevel3Advanced.problem085_findPalindromeStrings();
        streamLevel3Advanced.problem086_countPalindromeStrings();
        streamLevel3Advanced.problem087_longestPalindrome();
        streamLevel3Advanced.problem088_partitionEvenOdd();
        streamLevel3Advanced.problem089_partitionEmployeesAge();
        streamLevel3Advanced.problem090_partitionSalaries();

// 091 - 101
        streamLevel3Advanced.problem091_highestSalaryPerDepartment();
        streamLevel3Advanced.problem092_lowestSalaryPerDepartment();
        streamLevel3Advanced.problem093_secondHighestSalaryPerDepartment();
        streamLevel3Advanced.problem094_youngestEmployeePerDepartment();
        streamLevel3Advanced.problem095_oldestEmployeePerDepartment();
        streamLevel3Advanced.problem096_groupEmployeesByDepartmentAndAge();
        streamLevel3Advanced.problem097_multiLevelGrouping();
        streamLevel3Advanced.problem098_departmentHighestAvgSalary();
        streamLevel3Advanced.problem099_departmentLowestAvgSalary();
        streamLevel3Advanced.problem100_employeesSortedSalaryDescAgeAsc();
        streamLevel3Advanced.problem101_salaryHistogram();
        streamLevel3Advanced.problem102_employeeMapById();
        streamLevel3Advanced.problem104_handleDuplicateKeysToMap();

    }
}