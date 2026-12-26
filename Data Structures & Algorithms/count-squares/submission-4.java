class CountSquares {
    HashMap<List<Integer>, Integer> mp;
    List<int[]> arr;

    public CountSquares() {
        mp = new HashMap<>();
        // arr = new ArrayList<>();
    }
    
    public void add(int[] point) {
        List<Integer> coordinates = List.of(point[0], point[1]);
        mp.put(coordinates, mp.getOrDefault(coordinates, 0) + 1);
        // arr.add(point);
    }
    
    public int count(int[] point) {
        int count = 0;

        for(Map.Entry<List<Integer>, Integer> entry : mp.entrySet()) {
            List<Integer> coordinates = entry.getKey();

            boolean isDiagonal = (
                (Math.abs(point[0] - coordinates.get(0)) == Math.abs(point[1] - coordinates.get(1))) &&
                (point[0] != coordinates.get(0) && point[1] != coordinates.get(1))
            );

            if(!isDiagonal) continue;
            
            List<Integer> a = List.of(coordinates.get(0), point[1]);
            List<Integer> b = List.of(point[0], coordinates.get(1));

            count += mp.getOrDefault(a, 0) * mp.getOrDefault(b, 0) * entry.getValue();
        }

        return count;
    }
}
