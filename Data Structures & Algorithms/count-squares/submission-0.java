class CountSquares {
    HashMap<List<Integer>, Integer> mp;
    List<int[]> arr;

    public CountSquares() {
        mp = new HashMap<>();
        arr = new ArrayList<>();
    }
    
    public void add(int[] point) {
        List<Integer> coordinates = new ArrayList<>(Arrays.asList(point[0], point[1]));
        mp.put(coordinates, mp.getOrDefault(coordinates, 0) + 1);
        arr.add(point);
    }
    
    public int count(int[] point) {
        int count = 0;

        for(int[] coordinates : arr) {
            boolean isDiagonal = (
                (Math.abs(point[0] - coordinates[0]) == Math.abs(point[1] - coordinates[1])) &&
                (point[0] != coordinates[0] && point[1] != coordinates[1])
            );

            if(!isDiagonal) continue;
            
            List<Integer> a = new ArrayList<>(Arrays.asList(coordinates[0], point[1]));
            List<Integer> b = new ArrayList<>(Arrays.asList(point[0], coordinates[1]));

            count += mp.getOrDefault(a, 0) * mp.getOrDefault(b, 0);
        }

        return count;
    }
}
