package ex2.filter;

/**
 * @author saade
 **/
public class SharpenFilter implements FilterStrategy{
    @Override
    public int[] filter(int[] data) {
        System.out.println("SharpenFilter: apply sharpen");
        return data;
    }
}
