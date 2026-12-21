class Task {
    char name;
    int operations;
    int nextTime;

    Task(char name, int operations) {
        this.name = name;
        this.operations = operations;
    }

    Task(char name, int operations, int nextTime) {
        this.name = name;
        this.operations = operations;
        this.nextTime = nextTime;
    }
}

class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Task> heap = new PriorityQueue<>((a, b) -> {
            return b.operations - a.operations;
        });

        HashMap<Character, Integer> map = new HashMap<>();
        Queue<Task> cooldown = new ArrayDeque<>();

        for(char task : tasks) {
            map.put(task, map.getOrDefault(task, 0) + 1);
        }

        for(Map.Entry<Character, Integer> task : map.entrySet()) {
            Character name = task.getKey();
            Integer operations = task.getValue();

            heap.add(new Task(name, operations));
        }

        int cycles = 0;

        while(!heap.isEmpty() || !cooldown.isEmpty()) {
            if(!cooldown.isEmpty() && cooldown.peek().nextTime <= cycles) {
                heap.add(cooldown.poll());
            }

            cycles++;

            if(!heap.isEmpty()) {
                Task task = heap.poll();

                if(task.operations > 1) {
                    cooldown.add(new Task(task.name, task.operations - 1, cycles + n));
                }
            }
        }

        return cycles;
    }
}
