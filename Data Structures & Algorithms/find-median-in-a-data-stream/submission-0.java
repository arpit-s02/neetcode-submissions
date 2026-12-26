class MedianFinder {
    PriorityQueue<Integer> smallHeap;
    PriorityQueue<Integer> largeHeap;

    public MedianFinder() {
        smallHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        largeHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        smallHeap.add(num);

        int largeHeapMin = !largeHeap.isEmpty() 
            ? largeHeap.peek()
            : Integer.MAX_VALUE;

        if((smallHeap.size() - largeHeap.size()) >= 2) {
            largeHeap.add(smallHeap.poll());
        }

        if(smallHeap.peek() > largeHeapMin) {
            largeHeap.add(smallHeap.poll());
        }

        largeHeapMin = !largeHeap.isEmpty() 
            ? largeHeap.peek()
            : Integer.MAX_VALUE;

        if((largeHeap.size() - smallHeap.size()) >= 2) {
            smallHeap.add(largeHeap.poll());
        }
    }
    
    public double findMedian() {
        if(smallHeap.size() == largeHeap.size()) {
            return (smallHeap.peek() + largeHeap.peek()) / 2.0;
        }

        if(smallHeap.size() > largeHeap.size()) {
            return smallHeap.peek();
        }

        return largeHeap.peek();
    }
}
