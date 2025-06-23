import org.junit.Assert;
import org.junit.Test;

public class RefundCalculatorTests {

    @Test
    public void shouldRefundFullPriceMoreThan10Days() {
        var actualResult = getRefundTicketPricePercent(241,
            false,false);
        Assert.assertEquals(Integer.valueOf(100), actualResult);
    }

    @Test
    public void shouldRefundFullPrice() {
        var actualResult = getRefundTicketPricePercent(240,
            false,false);
        Assert.assertEquals("Ожидается 100%, но функция возвращает 50%",
            Integer.valueOf(100), actualResult);
    }

    @Test
    public void shouldRefundHalfPrice() {
        var actualResult = getRefundTicketPricePercent(144,
            false, false);
        Assert.assertEquals(Integer.valueOf(50), actualResult);
    }

    @Test
    public void shouldReturnThirtyPercent() {
        var actualResult = getRefundTicketPricePercent(120,
            false,false);
        Assert.assertEquals(Integer.valueOf(30),actualResult);
    }

    @Test
    public void shouldReturnZero() {
        var actualResult = getRefundTicketPricePercent(72,
            false, false);
        Assert.assertEquals("Ожидается что стоимость билета не возвращается,"
            + "однако функция возвращает 30%",Integer.valueOf(0), actualResult);
    }

    @Test
    public void testFullConcertCancelled() {
        var actualResult = getRefundTicketPricePercent(24,
            true,true);
        Assert.assertEquals(Integer.valueOf(100), actualResult);
    }

    @Test
    public void testBeforeConcertFourHours() {
        var actualResult = getRefundTicketPricePercent(4,
            false,false);
        Assert.assertEquals("Ожидается что стоимость билета не возвращается,"
            + "однако функция возвращает 30%",Integer.valueOf(0), actualResult);
    }

    private Integer getRefundTicketPricePercent(Integer hoursBeforeConcert, Boolean wasConcertCancelled, Boolean wasConcertRescheduled)
    {
        if(wasConcertCancelled && wasConcertRescheduled) return 100;
        if(hoursBeforeConcert > 240) return 100;
        if(hoursBeforeConcert >= 144 && hoursBeforeConcert <= 240) return 50;
        if(hoursBeforeConcert > 3 && hoursBeforeConcert <= 144) return 30;
        return 0;
    }

}
