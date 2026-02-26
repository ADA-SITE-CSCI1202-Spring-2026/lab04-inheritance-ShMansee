public class exc7 {


    public int min(int a, int b) {
        if (a < b)
            return a;
        else
            return b;
    }
    public int max(int a, int b) {
        if (a > b)
            return a;
        else
            return b;
    }
    public int sum(int[] args) {
        int total = 0;

        for (int i = 0; i < args.length; i++) {
            total += args[i];
        }

        return total;
    }
}

// f: so it will not belong to object but to data and you dont use instance variables ;