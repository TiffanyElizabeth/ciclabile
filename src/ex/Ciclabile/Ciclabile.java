package ex.Ciclabile;

public class Ciclabile {
    private int[] nums;
    private int index;

    // constructor
    public Ciclabile(int[] nums) {
        this.nums = nums;
        this.index = 0;
    }

    // getters and setters
    public int[] getNums() {
        return this.nums;
    }

    public void setNums(int[] nums) {
        this.nums = nums;
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    // methods
    public int getNextElement() {
        return nums[index++];
    }

    public boolean hasMoreElements() {
        if (index < nums.length) {
            return true;
        } else {
            return false;
        }
    }

}
