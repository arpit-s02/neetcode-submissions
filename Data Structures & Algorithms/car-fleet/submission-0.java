class Pair {
    int pos;
    int speed;

    Pair(int pos, int speed) {
        this.pos = pos;
        this.speed = speed;
    }
}

class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Pair[] arr = new Pair[position.length];
        Stack<Double> timings = new Stack<>();

        for(int i = 0; i < position.length; i++) {
            arr[i] = new Pair(position[i], speed[i]);
        }

        Arrays.sort(arr, (a, b) -> b.pos - a.pos);

        for(int i = 0; i < arr.length; i++) {
            Double time = ((double) target - arr[i].pos) / arr[i].speed;

            if(timings.empty() || time > timings.peek()) {
                timings.push(time);
            }
        }

        return timings.size();
    }
}
