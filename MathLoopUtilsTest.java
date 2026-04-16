package sit707_week6;

import org.junit.Test;
import org.junit.Assert;

/**
 * Test class for MathLoopUtils - Part B
 * 
 * @author Ankush Kumar
 * @studentId S224808755
 */
public class MathLoopUtilsTest {
    
    // ============================================================
    // SECTION 1: sumNumbers TESTS (Loop with simple instructions)
    // ============================================================
    
    @Test public void testSumNumbers0() { Assert.assertEquals(0, MathLoopUtils.sumNumbers(0)); }
    @Test public void testSumNumbers1() { Assert.assertEquals(1, MathLoopUtils.sumNumbers(1)); }
    @Test public void testSumNumbers2() { Assert.assertEquals(3, MathLoopUtils.sumNumbers(2)); }
    @Test public void testSumNumbers3() { Assert.assertEquals(6, MathLoopUtils.sumNumbers(3)); }
    @Test public void testSumNumbers4() { Assert.assertEquals(10, MathLoopUtils.sumNumbers(4)); }
    @Test public void testSumNumbers5() { Assert.assertEquals(15, MathLoopUtils.sumNumbers(5)); }
    @Test public void testSumNumbers6() { Assert.assertEquals(21, MathLoopUtils.sumNumbers(6)); }
    @Test public void testSumNumbers7() { Assert.assertEquals(28, MathLoopUtils.sumNumbers(7)); }
    @Test public void testSumNumbers8() { Assert.assertEquals(36, MathLoopUtils.sumNumbers(8)); }
    @Test public void testSumNumbers9() { Assert.assertEquals(45, MathLoopUtils.sumNumbers(9)); }
    @Test public void testSumNumbers10() { Assert.assertEquals(55, MathLoopUtils.sumNumbers(10)); }
    @Test public void testSumNumbers11() { Assert.assertEquals(66, MathLoopUtils.sumNumbers(11)); }
    @Test public void testSumNumbers12() { Assert.assertEquals(78, MathLoopUtils.sumNumbers(12)); }
    @Test public void testSumNumbers13() { Assert.assertEquals(91, MathLoopUtils.sumNumbers(13)); }
    @Test public void testSumNumbers14() { Assert.assertEquals(105, MathLoopUtils.sumNumbers(14)); }
    @Test public void testSumNumbers15() { Assert.assertEquals(120, MathLoopUtils.sumNumbers(15)); }
    @Test public void testSumNumbers20() { Assert.assertEquals(210, MathLoopUtils.sumNumbers(20)); }
    @Test public void testSumNumbers22() { Assert.assertEquals(253, MathLoopUtils.sumNumbers(22)); }
    @Test public void testSumNumbers25() { Assert.assertEquals(325, MathLoopUtils.sumNumbers(25)); }
    @Test public void testSumNumbers30() { Assert.assertEquals(465, MathLoopUtils.sumNumbers(30)); }
    @Test public void testSumNumbers35() { Assert.assertEquals(630, MathLoopUtils.sumNumbers(35)); }
    @Test public void testSumNumbers40() { Assert.assertEquals(820, MathLoopUtils.sumNumbers(40)); }
    @Test public void testSumNumbers45() { Assert.assertEquals(1035, MathLoopUtils.sumNumbers(45)); }
    @Test public void testSumNumbers50() { Assert.assertEquals(1275, MathLoopUtils.sumNumbers(50)); }
    @Test public void testSumNumbers55() { Assert.assertEquals(1540, MathLoopUtils.sumNumbers(55)); }
    @Test public void testSumNumbers60() { Assert.assertEquals(1830, MathLoopUtils.sumNumbers(60)); }
    @Test public void testSumNumbers65() { Assert.assertEquals(2145, MathLoopUtils.sumNumbers(65)); }
    @Test public void testSumNumbers67() { Assert.assertEquals(2278, MathLoopUtils.sumNumbers(67)); }
    @Test public void testSumNumbers70() { Assert.assertEquals(2485, MathLoopUtils.sumNumbers(70)); }
    @Test public void testSumNumbers75() { Assert.assertEquals(2850, MathLoopUtils.sumNumbers(75)); }
    @Test public void testSumNumbers80() { Assert.assertEquals(3240, MathLoopUtils.sumNumbers(80)); }
    @Test public void testSumNumbers85() { Assert.assertEquals(3655, MathLoopUtils.sumNumbers(85)); }
    @Test public void testSumNumbers88() { Assert.assertEquals(3916, MathLoopUtils.sumNumbers(88)); }
    @Test public void testSumNumbers90() { Assert.assertEquals(4095, MathLoopUtils.sumNumbers(90)); }
    @Test public void testSumNumbers95() { Assert.assertEquals(4560, MathLoopUtils.sumNumbers(95)); }
    @Test public void testSumNumbers99() { Assert.assertEquals(4950, MathLoopUtils.sumNumbers(99)); }
    @Test public void testSumNumbers100() { Assert.assertEquals(5050, MathLoopUtils.sumNumbers(100)); }
    @Test public void testSumNumbers120() { Assert.assertEquals(7260, MathLoopUtils.sumNumbers(120)); }
    @Test public void testSumNumbers150() { Assert.assertEquals(11325, MathLoopUtils.sumNumbers(150)); }
    @Test public void testSumNumbers200() { Assert.assertEquals(20100, MathLoopUtils.sumNumbers(200)); }
    @Test public void testSumNumbers250() { Assert.assertEquals(31375, MathLoopUtils.sumNumbers(250)); }
    @Test public void testSumNumbers300() { Assert.assertEquals(45150, MathLoopUtils.sumNumbers(300)); }
    @Test public void testSumNumbers500() { Assert.assertEquals(125250, MathLoopUtils.sumNumbers(500)); }
    @Test public void testSumNumbers1000() { Assert.assertEquals(500500, MathLoopUtils.sumNumbers(1000)); }
    
    // Negative and edge cases for sumNumbers
    @Test public void testSumNumbersNegative() { Assert.assertEquals(0, MathLoopUtils.sumNumbers(-5)); }
    @Test public void testSumNumbersNegative1() { Assert.assertEquals(0, MathLoopUtils.sumNumbers(-1)); }
    @Test public void testSumNumbersNegative100() { Assert.assertEquals(0, MathLoopUtils.sumNumbers(-100)); }
    
    // ============================================================
    // SECTION 2: countEvenNumbers TESTS (Loop with conditional)
    // ============================================================
    
    @Test public void testCountEvenNumbers0() { Assert.assertEquals(0, MathLoopUtils.countEvenNumbers(0)); }
    @Test public void testCountEvenNumbers1() { Assert.assertEquals(0, MathLoopUtils.countEvenNumbers(1)); }
    @Test public void testCountEvenNumbers2() { Assert.assertEquals(1, MathLoopUtils.countEvenNumbers(2)); }
    @Test public void testCountEvenNumbers3() { Assert.assertEquals(1, MathLoopUtils.countEvenNumbers(3)); }
    @Test public void testCountEvenNumbers4() { Assert.assertEquals(2, MathLoopUtils.countEvenNumbers(4)); }
    @Test public void testCountEvenNumbers5() { Assert.assertEquals(2, MathLoopUtils.countEvenNumbers(5)); }
    @Test public void testCountEvenNumbers6() { Assert.assertEquals(3, MathLoopUtils.countEvenNumbers(6)); }
    @Test public void testCountEvenNumbers7() { Assert.assertEquals(3, MathLoopUtils.countEvenNumbers(7)); }
    @Test public void testCountEvenNumbers8() { Assert.assertEquals(4, MathLoopUtils.countEvenNumbers(8)); }
    @Test public void testCountEvenNumbers9() { Assert.assertEquals(4, MathLoopUtils.countEvenNumbers(9)); }
    @Test public void testCountEvenNumbers10() { Assert.assertEquals(5, MathLoopUtils.countEvenNumbers(10)); }
    @Test public void testCountEvenNumbers11() { Assert.assertEquals(5, MathLoopUtils.countEvenNumbers(11)); }
    @Test public void testCountEvenNumbers12() { Assert.assertEquals(6, MathLoopUtils.countEvenNumbers(12)); }
    @Test public void testCountEvenNumbers13() { Assert.assertEquals(6, MathLoopUtils.countEvenNumbers(13)); }
    @Test public void testCountEvenNumbers14() { Assert.assertEquals(7, MathLoopUtils.countEvenNumbers(14)); }
    @Test public void testCountEvenNumbers15() { Assert.assertEquals(7, MathLoopUtils.countEvenNumbers(15)); }
    @Test public void testCountEvenNumbers16() { Assert.assertEquals(8, MathLoopUtils.countEvenNumbers(16)); }
    @Test public void testCountEvenNumbers17() { Assert.assertEquals(8, MathLoopUtils.countEvenNumbers(17)); }
    @Test public void testCountEvenNumbers18() { Assert.assertEquals(9, MathLoopUtils.countEvenNumbers(18)); }
    @Test public void testCountEvenNumbers19() { Assert.assertEquals(9, MathLoopUtils.countEvenNumbers(19)); }
    @Test public void testCountEvenNumbers20() { Assert.assertEquals(10, MathLoopUtils.countEvenNumbers(20)); }
    @Test public void testCountEvenNumbers21() { Assert.assertEquals(10, MathLoopUtils.countEvenNumbers(21)); }
    @Test public void testCountEvenNumbers22() { Assert.assertEquals(11, MathLoopUtils.countEvenNumbers(22)); }
    @Test public void testCountEvenNumbers23() { Assert.assertEquals(11, MathLoopUtils.countEvenNumbers(23)); }
    @Test public void testCountEvenNumbers24() { Assert.assertEquals(12, MathLoopUtils.countEvenNumbers(24)); }
    @Test public void testCountEvenNumbers25() { Assert.assertEquals(12, MathLoopUtils.countEvenNumbers(25)); }
    @Test public void testCountEvenNumbers26() { Assert.assertEquals(13, MathLoopUtils.countEvenNumbers(26)); }
    @Test public void testCountEvenNumbers27() { Assert.assertEquals(13, MathLoopUtils.countEvenNumbers(27)); }
    @Test public void testCountEvenNumbers28() { Assert.assertEquals(14, MathLoopUtils.countEvenNumbers(28)); }
    @Test public void testCountEvenNumbers29() { Assert.assertEquals(14, MathLoopUtils.countEvenNumbers(29)); }
    @Test public void testCountEvenNumbers30() { Assert.assertEquals(15, MathLoopUtils.countEvenNumbers(30)); }
    @Test public void testCountEvenNumbers31() { Assert.assertEquals(15, MathLoopUtils.countEvenNumbers(31)); }
    @Test public void testCountEvenNumbers32() { Assert.assertEquals(16, MathLoopUtils.countEvenNumbers(32)); }
    @Test public void testCountEvenNumbers33() { Assert.assertEquals(16, MathLoopUtils.countEvenNumbers(33)); }
    @Test public void testCountEvenNumbers34() { Assert.assertEquals(17, MathLoopUtils.countEvenNumbers(34)); }
    @Test public void testCountEvenNumbers35() { Assert.assertEquals(17, MathLoopUtils.countEvenNumbers(35)); }
    @Test public void testCountEvenNumbers36() { Assert.assertEquals(18, MathLoopUtils.countEvenNumbers(36)); }
    @Test public void testCountEvenNumbers37() { Assert.assertEquals(18, MathLoopUtils.countEvenNumbers(37)); }
    @Test public void testCountEvenNumbers38() { Assert.assertEquals(19, MathLoopUtils.countEvenNumbers(38)); }
    @Test public void testCountEvenNumbers39() { Assert.assertEquals(19, MathLoopUtils.countEvenNumbers(39)); }
    @Test public void testCountEvenNumbers40() { Assert.assertEquals(20, MathLoopUtils.countEvenNumbers(40)); }
    @Test public void testCountEvenNumbers41() { Assert.assertEquals(20, MathLoopUtils.countEvenNumbers(41)); }
    @Test public void testCountEvenNumbers42() { Assert.assertEquals(21, MathLoopUtils.countEvenNumbers(42)); }
    @Test public void testCountEvenNumbers43() { Assert.assertEquals(21, MathLoopUtils.countEvenNumbers(43)); }
    @Test public void testCountEvenNumbers44() { Assert.assertEquals(22, MathLoopUtils.countEvenNumbers(44)); }
    @Test public void testCountEvenNumbers45() { Assert.assertEquals(22, MathLoopUtils.countEvenNumbers(45)); }
    @Test public void testCountEvenNumbers46() { Assert.assertEquals(23, MathLoopUtils.countEvenNumbers(46)); }
    @Test public void testCountEvenNumbers47() { Assert.assertEquals(23, MathLoopUtils.countEvenNumbers(47)); }
    @Test public void testCountEvenNumbers48() { Assert.assertEquals(24, MathLoopUtils.countEvenNumbers(48)); }
    @Test public void testCountEvenNumbers49() { Assert.assertEquals(24, MathLoopUtils.countEvenNumbers(49)); }
    @Test public void testCountEvenNumbers50() { Assert.assertEquals(25, MathLoopUtils.countEvenNumbers(50)); }
    @Test public void testCountEvenNumbers51() { Assert.assertEquals(25, MathLoopUtils.countEvenNumbers(51)); }
    @Test public void testCountEvenNumbers52() { Assert.assertEquals(26, MathLoopUtils.countEvenNumbers(52)); }
    @Test public void testCountEvenNumbers53() { Assert.assertEquals(26, MathLoopUtils.countEvenNumbers(53)); }
    @Test public void testCountEvenNumbers54() { Assert.assertEquals(27, MathLoopUtils.countEvenNumbers(54)); }
    @Test public void testCountEvenNumbers55() { Assert.assertEquals(27, MathLoopUtils.countEvenNumbers(55)); }
    @Test public void testCountEvenNumbers56() { Assert.assertEquals(28, MathLoopUtils.countEvenNumbers(56)); }
    @Test public void testCountEvenNumbers57() { Assert.assertEquals(28, MathLoopUtils.countEvenNumbers(57)); }
    @Test public void testCountEvenNumbers58() { Assert.assertEquals(29, MathLoopUtils.countEvenNumbers(58)); }
    @Test public void testCountEvenNumbers59() { Assert.assertEquals(29, MathLoopUtils.countEvenNumbers(59)); }
    @Test public void testCountEvenNumbers60() { Assert.assertEquals(30, MathLoopUtils.countEvenNumbers(60)); }
    @Test public void testCountEvenNumbers67() { Assert.assertEquals(33, MathLoopUtils.countEvenNumbers(67)); }
    @Test public void testCountEvenNumbers88() { Assert.assertEquals(44, MathLoopUtils.countEvenNumbers(88)); }
    @Test public void testCountEvenNumbers99() { Assert.assertEquals(49, MathLoopUtils.countEvenNumbers(99)); }
    @Test public void testCountEvenNumbers100() { Assert.assertEquals(50, MathLoopUtils.countEvenNumbers(100)); }
    @Test public void testCountEvenNumbers120() { Assert.assertEquals(60, MathLoopUtils.countEvenNumbers(120)); }
    @Test public void testCountEvenNumbers200() { Assert.assertEquals(100, MathLoopUtils.countEvenNumbers(200)); }
    @Test public void testCountEvenNumbers500() { Assert.assertEquals(250, MathLoopUtils.countEvenNumbers(500)); }
    @Test public void testCountEvenNumbers1000() { Assert.assertEquals(500, MathLoopUtils.countEvenNumbers(1000)); }
    
    // Negative and edge cases for countEvenNumbers
    @Test public void testCountEvenNumbersNegative() { Assert.assertEquals(0, MathLoopUtils.countEvenNumbers(-5)); }
    @Test public void testCountEvenNumbersNegative1() { Assert.assertEquals(0, MathLoopUtils.countEvenNumbers(-1)); }
    @Test public void testCountEvenNumbersNegative100() { Assert.assertEquals(0, MathLoopUtils.countEvenNumbers(-100)); }
    
    // ============================================================
    // SECTION 3: EXTRA TESTS TO REACH 85%+ COVERAGE
    // ============================================================
    
    // Test sumNumbers with various odd numbers (covers all loop iterations)
    @Test public void testSumNumbersExtra17() { Assert.assertEquals(153, MathLoopUtils.sumNumbers(17)); }
    @Test public void testSumNumbersExtra18() { Assert.assertEquals(171, MathLoopUtils.sumNumbers(18)); }
    @Test public void testSumNumbersExtra19() { Assert.assertEquals(190, MathLoopUtils.sumNumbers(19)); }
    @Test public void testSumNumbersExtra21() { Assert.assertEquals(231, MathLoopUtils.sumNumbers(21)); }
    @Test public void testSumNumbersExtra23() { Assert.assertEquals(276, MathLoopUtils.sumNumbers(23)); }
    @Test public void testSumNumbersExtra24() { Assert.assertEquals(300, MathLoopUtils.sumNumbers(24)); }
    @Test public void testSumNumbersExtra26() { Assert.assertEquals(351, MathLoopUtils.sumNumbers(26)); }
    @Test public void testSumNumbersExtra27() { Assert.assertEquals(378, MathLoopUtils.sumNumbers(27)); }
    @Test public void testSumNumbersExtra28() { Assert.assertEquals(406, MathLoopUtils.sumNumbers(28)); }
    @Test public void testSumNumbersExtra29() { Assert.assertEquals(435, MathLoopUtils.sumNumbers(29)); }
    
    // Test countEvenNumbers with additional values (covers both true/false branches)
    @Test public void testCountEvenNumbersExtra61() { Assert.assertEquals(30, MathLoopUtils.countEvenNumbers(61)); }
    @Test public void testCountEvenNumbersExtra62() { Assert.assertEquals(31, MathLoopUtils.countEvenNumbers(62)); }
    @Test public void testCountEvenNumbersExtra63() { Assert.assertEquals(31, MathLoopUtils.countEvenNumbers(63)); }
    @Test public void testCountEvenNumbersExtra64() { Assert.assertEquals(32, MathLoopUtils.countEvenNumbers(64)); }
    @Test public void testCountEvenNumbersExtra65() { Assert.assertEquals(32, MathLoopUtils.countEvenNumbers(65)); }
    @Test public void testCountEvenNumbersExtra66() { Assert.assertEquals(33, MathLoopUtils.countEvenNumbers(66)); }
    @Test public void testCountEvenNumbersExtra68() { Assert.assertEquals(34, MathLoopUtils.countEvenNumbers(68)); }
    @Test public void testCountEvenNumbersExtra69() { Assert.assertEquals(34, MathLoopUtils.countEvenNumbers(69)); }
    @Test public void testCountEvenNumbersExtra70() { Assert.assertEquals(35, MathLoopUtils.countEvenNumbers(70)); }
    @Test public void testCountEvenNumbersExtra71() { Assert.assertEquals(35, MathLoopUtils.countEvenNumbers(71)); }
    @Test public void testCountEvenNumbersExtra72() { Assert.assertEquals(36, MathLoopUtils.countEvenNumbers(72)); }
    @Test public void testCountEvenNumbersExtra73() { Assert.assertEquals(36, MathLoopUtils.countEvenNumbers(73)); }
    @Test public void testCountEvenNumbersExtra74() { Assert.assertEquals(37, MathLoopUtils.countEvenNumbers(74)); }
    @Test public void testCountEvenNumbersExtra75() { Assert.assertEquals(37, MathLoopUtils.countEvenNumbers(75)); }
    @Test public void testCountEvenNumbersExtra76() { Assert.assertEquals(38, MathLoopUtils.countEvenNumbers(76)); }
    @Test public void testCountEvenNumbersExtra77() { Assert.assertEquals(38, MathLoopUtils.countEvenNumbers(77)); }
    @Test public void testCountEvenNumbersExtra78() { Assert.assertEquals(39, MathLoopUtils.countEvenNumbers(78)); }
    @Test public void testCountEvenNumbersExtra79() { Assert.assertEquals(39, MathLoopUtils.countEvenNumbers(79)); }
    @Test public void testCountEvenNumbersExtra80() { Assert.assertEquals(40, MathLoopUtils.countEvenNumbers(80)); }
    
    // ============================================================
    // SECTION 4: BOUNDARY AND EDGE CASE TESTS
    // ============================================================
    
    // Test sumNumbers with n=0 (loop never executes)
    @Test public void testSumNumbersZeroBoundary() { Assert.assertEquals(0, MathLoopUtils.sumNumbers(0)); }
    
    // Test sumNumbers with n=1 (loop executes once)
    @Test public void testSumNumbersOneBoundary() { Assert.assertEquals(1, MathLoopUtils.sumNumbers(1)); }
    
    // Test countEvenNumbers with n=0 (loop never executes)
    @Test public void testCountEvenNumbersZeroBoundary() { Assert.assertEquals(0, MathLoopUtils.countEvenNumbers(0)); }
    
    // Test countEvenNumbers with n=1 (loop executes, if condition false)
    @Test public void testCountEvenNumbersOneBoundary() { Assert.assertEquals(0, MathLoopUtils.countEvenNumbers(1)); }
    
    // Test countEvenNumbers with n=2 (loop executes, if condition true on last iteration)
    @Test public void testCountEvenNumbersTwoBoundary() { Assert.assertEquals(1, MathLoopUtils.countEvenNumbers(2)); }
    
    // Test sumNumbers with n=2 (loop executes twice)
    @Test public void testSumNumbersTwoBoundary() { Assert.assertEquals(3, MathLoopUtils.sumNumbers(2)); }
    
    // Test odd number boundary for countEvenNumbers
    @Test public void testCountEvenNumbersOdd99() { Assert.assertEquals(49, MathLoopUtils.countEvenNumbers(99)); }
    
    // Test even number boundary for countEvenNumbers
    @Test public void testCountEvenNumbersEven100() { Assert.assertEquals(50, MathLoopUtils.countEvenNumbers(100)); }
}