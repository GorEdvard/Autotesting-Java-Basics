import org.junit.Assert;
import org.junit.Test;

public class TestResults {
  @Test
  public void testLowerBoundMark2() {
    var actualResult = getMarkResult(0);
    Assert.assertEquals( "2", actualResult);
  }

  @Test
  public void testUpperBoundMark2() {
    var actualResult = getMarkResult(35);
    Assert.assertEquals( "2", actualResult);
  }

  @Test
  public void testLowerBoundMark3() {
    var actualResult = getMarkResult(36);
    Assert.assertEquals( "3", actualResult);
  }

  @Test
  public void testUpperBoundMark3() {
    var actualResult = getMarkResult(56);
    Assert.assertEquals( "3", actualResult);
  }

  @Test
  public void testLowerBoundMark4() {
    var actualResult = getMarkResult(57);
    Assert.assertEquals( "4", actualResult);
  }

  @Test
  public void testUpperBoundMark4() {
    var actualResult = getMarkResult(71);
    Assert.assertEquals( "4", actualResult);
  }

  @Test
  public void testLowerBoundMark5() {
    var actualResult = getMarkResult(72);
    Assert.assertEquals( "5", actualResult);
  }

  @Test
  public void testUpperBoundMark5() {
    var actualResult = getMarkResult(100);
    Assert.assertEquals( "5", actualResult);
  }

  @Test
  public void testNegativeMark() {
    var actualResult = getMarkResult(-1);
    Assert.assertEquals( "no mark result", actualResult);
  }

  @Test
  public void testAboveMaxMark() {
    var actualResult = getMarkResult(101);
    Assert.assertEquals( "no mark result", actualResult);
  }


  private String getMarkResult(Integer mark)
  {
    if(mark >= 0 && mark <= 35) return "2";
    if(mark > 35 && mark <= 56) return "3";
    if(mark > 56 && mark < 71) return "4";
    if(mark > 72 && mark < 100) return "5";
    return "no mark result";
  }
}
