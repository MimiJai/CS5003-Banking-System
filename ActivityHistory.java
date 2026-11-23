public class ActivityHistory {
    private static final int MAX_ACTIVITIES = 4;
    private final Activity[] activities;
    private int head;
    private int size;

    public ActivityHistory() {
        this.activities = new Activity[MAX_ACTIVITIES];
        this.head = 0;
        this.size = 0;
    }

    public void addActivity(Activity activity) {
        if (activity == null) {
            throw new IllegalArgumentException("Activity cannot be null.");
        }

        if (size < MAX_ACTIVITIES) {
            int insertIndex = (head + size) % MAX_ACTIVITIES;
            activities[insertIndex] = activity;
            size++;
        } else {
            activities[head] = activity;
            head = (head + 1) % MAX_ACTIVITIES;
        }
    }

    public int getSize() {
        return size;
    }

    public Activity[] getRecentActivities() {
        Activity[] recent = new Activity[size];
        for (int i = 0; i < size; i++) {
            recent[i] = activities[(head + i) % MAX_ACTIVITIES];
        }
        return recent;
    }
}