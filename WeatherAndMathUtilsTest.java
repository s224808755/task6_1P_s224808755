package sit707_week6;

import org.junit.Test;
import org.junit.Assert;

public class WeatherAndMathUtilsTest {
    
    @Test
    public void testStudentIdentity() {
        Assert.assertNotNull("S224808755");
    }

    @Test
    public void testStudentName() {
        Assert.assertNotNull("Ankush Kumar");
    }
    
    @Test public void testCancelWind() { Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(71, 0)); }
    @Test public void testCancelRain() { Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(0, 7)); }
    @Test public void testCancelBoth() { Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(50, 5)); }
    @Test public void testWarnWind() { Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(50, 2)); }
    @Test public void testWarnRain() { Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(30, 5)); }
    @Test public void testClear() { Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(30, 2)); }
    
    @Test(expected = IllegalArgumentException.class)
    public void testNegativeWind() { WeatherAndMathUtils.weatherAdvice(-1, 5); }
    
    @Test(expected = IllegalArgumentException.class)
    public void testNegativeRain() { WeatherAndMathUtils.weatherAdvice(50, -1); }
    
    @Test public void testEvenTrue() { Assert.assertTrue(WeatherAndMathUtils.isEven(2)); }
    @Test public void testEvenFalse() { Assert.assertFalse(WeatherAndMathUtils.isEven(1)); }
    
    @Test public void testPrime2() { Assert.assertTrue(WeatherAndMathUtils.isPrime(2)); }
    @Test public void testPrime3() { Assert.assertTrue(WeatherAndMathUtils.isPrime(3)); }
    @Test public void testPrime5() { Assert.assertTrue(WeatherAndMathUtils.isPrime(5)); }
    @Test public void testPrime7() { Assert.assertTrue(WeatherAndMathUtils.isPrime(7)); }
    @Test public void testNotPrime4() { Assert.assertFalse(WeatherAndMathUtils.isPrime(4)); }
    @Test public void testNotPrime6() { Assert.assertFalse(WeatherAndMathUtils.isPrime(6)); }
    @Test public void testNotPrime9() { Assert.assertFalse(WeatherAndMathUtils.isPrime(9)); }






// ========== ADD THESE TESTS TO YOUR PART A TEST FILE ==========

// More WARN tests to cover the branch fully
@Test public void testWarnWindAt46() { Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(46, 0)); }
@Test public void testWarnRainAt4Point1() { Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(0, 4.1)); }
@Test public void testWarnRainAt5Point9() { Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(0, 5.9)); }
@Test public void testWarnWindAt69() { Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(69, 0)); }

// More CANCEL tests to cover all branches
@Test public void testCancelWindAt71() { Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(71, 0)); }
@Test public void testCancelRainAt6Point1() { Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(0, 6.1)); }
@Test public void testCancelWindAndRain() { Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(46, 4.1)); }

// More ALL CLEAR tests
@Test public void testAllClearLow() { Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(10, 1)); }
@Test public void testAllClearMedium() { Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(40, 3)); }

// More isPrime tests - ODD COMPOSITE numbers (covers loop return false)
@Test public void testPrime25() { Assert.assertFalse(WeatherAndMathUtils.isPrime(25)); }
@Test public void testPrime27() { Assert.assertFalse(WeatherAndMathUtils.isPrime(27)); }
@Test public void testPrime33() { Assert.assertFalse(WeatherAndMathUtils.isPrime(33)); }
@Test public void testPrime35() { Assert.assertFalse(WeatherAndMathUtils.isPrime(35)); }
@Test public void testPrime39() { Assert.assertFalse(WeatherAndMathUtils.isPrime(39)); }
@Test public void testPrime45() { Assert.assertFalse(WeatherAndMathUtils.isPrime(45)); }
@Test public void testPrime49() { Assert.assertFalse(WeatherAndMathUtils.isPrime(49)); }
@Test public void testPrime51() { Assert.assertFalse(WeatherAndMathUtils.isPrime(51)); }
@Test public void testPrime55() { Assert.assertFalse(WeatherAndMathUtils.isPrime(55)); }
@Test public void testPrime57() { Assert.assertFalse(WeatherAndMathUtils.isPrime(57)); }
@Test public void testPrime63() { Assert.assertFalse(WeatherAndMathUtils.isPrime(63)); }
@Test public void testPrime65() { Assert.assertFalse(WeatherAndMathUtils.isPrime(65)); }
@Test public void testPrime77() { Assert.assertFalse(WeatherAndMathUtils.isPrime(77)); }
@Test public void testPrime81() { Assert.assertFalse(WeatherAndMathUtils.isPrime(81)); }
@Test public void testPrime91() { Assert.assertFalse(WeatherAndMathUtils.isPrime(91)); }

// More isPrime tests - PRIME numbers (covers loop return true)
@Test public void testPrime13() { Assert.assertTrue(WeatherAndMathUtils.isPrime(13)); }
@Test public void testPrime17() { Assert.assertTrue(WeatherAndMathUtils.isPrime(17)); }
@Test public void testPrime19() { Assert.assertTrue(WeatherAndMathUtils.isPrime(19)); }
@Test public void testPrime23() { Assert.assertTrue(WeatherAndMathUtils.isPrime(23)); }
@Test public void testPrime29() { Assert.assertTrue(WeatherAndMathUtils.isPrime(29)); }
@Test public void testPrime31() { Assert.assertTrue(WeatherAndMathUtils.isPrime(31)); }
@Test public void testPrime37() { Assert.assertTrue(WeatherAndMathUtils.isPrime(37)); }
@Test public void testPrime41() { Assert.assertTrue(WeatherAndMathUtils.isPrime(41)); }
@Test public void testPrime43() { Assert.assertTrue(WeatherAndMathUtils.isPrime(43)); }
@Test public void testPrime47() { Assert.assertTrue(WeatherAndMathUtils.isPrime(47)); }
@Test public void testPrime53() { Assert.assertTrue(WeatherAndMathUtils.isPrime(53)); }
@Test public void testPrime59() { Assert.assertTrue(WeatherAndMathUtils.isPrime(59)); }
@Test public void testPrime61() { Assert.assertTrue(WeatherAndMathUtils.isPrime(61)); }
@Test public void testPrime67() { Assert.assertTrue(WeatherAndMathUtils.isPrime(67)); }
@Test public void testPrime71() { Assert.assertTrue(WeatherAndMathUtils.isPrime(71)); }
@Test public void testPrime73() { Assert.assertTrue(WeatherAndMathUtils.isPrime(73)); }
@Test public void testPrime79() { Assert.assertTrue(WeatherAndMathUtils.isPrime(79)); }
@Test public void testPrime83() { Assert.assertTrue(WeatherAndMathUtils.isPrime(83)); }
@Test public void testPrime89() { Assert.assertTrue(WeatherAndMathUtils.isPrime(89)); }
@Test public void testPrime97() { Assert.assertTrue(WeatherAndMathUtils.isPrime(97)); }









//More COMPOSITE numbers to cover the loop's "return false" line


@Test public void testComposite25() { Assert.assertFalse(WeatherAndMathUtils.isPrime(25)); }
@Test public void testComposite49() { Assert.assertFalse(WeatherAndMathUtils.isPrime(49)); }
@Test public void testComposite121() { Assert.assertFalse(WeatherAndMathUtils.isPrime(121)); }



@Test public void testComposite27() { Assert.assertFalse(WeatherAndMathUtils.isPrime(27)); }
@Test public void testComposite33() { Assert.assertFalse(WeatherAndMathUtils.isPrime(33)); }
@Test public void testComposite35() { Assert.assertFalse(WeatherAndMathUtils.isPrime(35)); }
@Test public void testComposite39() { Assert.assertFalse(WeatherAndMathUtils.isPrime(39)); }
@Test public void testComposite45() { Assert.assertFalse(WeatherAndMathUtils.isPrime(45)); }

@Test public void testComposite51() { Assert.assertFalse(WeatherAndMathUtils.isPrime(51)); }
@Test public void testComposite55() { Assert.assertFalse(WeatherAndMathUtils.isPrime(55)); }
@Test public void testComposite57() { Assert.assertFalse(WeatherAndMathUtils.isPrime(57)); }
@Test public void testComposite63() { Assert.assertFalse(WeatherAndMathUtils.isPrime(63)); }
@Test public void testComposite65() { Assert.assertFalse(WeatherAndMathUtils.isPrime(65)); }
@Test public void testComposite77() { Assert.assertFalse(WeatherAndMathUtils.isPrime(77)); }
@Test public void testComposite81() { Assert.assertFalse(WeatherAndMathUtils.isPrime(81)); }
@Test public void testComposite91() { Assert.assertFalse(WeatherAndMathUtils.isPrime(91)); }




@Test public void testPrime101() { Assert.assertTrue(WeatherAndMathUtils.isPrime(101)); }

@Test public void testComposite169() { Assert.assertFalse(WeatherAndMathUtils.isPrime(169)); }
@Test public void testWarnAt70Exactly() { Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(70, 0)); }


@Test public void testCancelCombined2() { Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(46, 4.1)); }



@Test
public void testPrimeNumber13() {
 Assert.assertTrue(WeatherAndMathUtils.isPrime(13));
}

@Test
public void testPrimeNumber17() {
 Assert.assertTrue(WeatherAndMathUtils.isPrime(17));
}

@Test
public void testPrimeNumber19() {
 Assert.assertTrue(WeatherAndMathUtils.isPrime(19));
}

@Test
public void testCompositeNumber25() {
 Assert.assertFalse(WeatherAndMathUtils.isPrime(25));
}

@Test
public void testCompositeNumber49() {
 Assert.assertFalse(WeatherAndMathUtils.isPrime(49));
}
}