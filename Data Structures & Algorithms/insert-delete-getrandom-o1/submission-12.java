class RandomizedSet {

    private Map<Integer, Integer> idxMap;
    private List<Integer> nums;
    private Random rd;

    public RandomizedSet() {
        idxMap = new HashMap<>();
        nums = new ArrayList<>();
        rd = new Random();
    }
    
    public boolean insert(int val) {
        boolean isPresent = idxMap.containsKey(val) ;

        if (!isPresent) {
            idxMap.put(val, nums.size());
            nums.add(val);
        }
        
        return !isPresent;
    }
    
    public boolean remove(int val) {
        if (!idxMap.containsKey(val)) return false;

        int lastElement = nums.get(nums.size() - 1);
        int valIdx = idxMap.get(val);
        // Swap val with lastElement
        nums.set(valIdx, lastElement);
        // Update lastElement idx in map
        idxMap.put(lastElement, valIdx);
        // Remove last element (O1);
        nums.remove(nums.size() - 1);
        // Remove from map
        idxMap.remove(val);

        return true;
    }
    
    public int getRandom() {
        return nums.get(rd.nextInt(nums.size()));
    }
}

/**
 * Your Randomizednums object will be instantiated and called as such:
 * Randomizednums obj = new Randomizednums();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */