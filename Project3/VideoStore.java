public class VideoStore {

    private Video[] store;
    private int count;

    public VideoStore() {
        store = new Video[10];
        count = 0;
    }

    public void addVideo(String name) {
        if (count == store.length) {
            // grow the array if it's full
            Video[] newStore = new Video[store.length * 2];
            System.arraycopy(store, 0, newStore, 0, store.length);
            store = newStore;
        }
        store[count] = new Video(name);
        count++;
        System.out.println("Video \"" + name + "\" added successfully.");
    }

    private Video findVideo(String name) {
        for (int i = 0; i < count; i++) {
            if (store[i].getName().equalsIgnoreCase(name)) {
                return store[i];
            }
        }
        return null;
    }

    public void doCheckout(String name) {
        Video v = findVideo(name);
        if (v != null) {
            v.doCheckout();
            System.out.println("Video \"" + name + "\" checked out successfully.");
        } else {
            System.out.println("Video \"" + name + "\" not found in inventory.");
        }
    }

    public void doReturn(String name) {
        Video v = findVideo(name);
        if (v != null) {
            v.doReturn();
            System.out.println("Video \"" + name + "\" returned successfully.");
        } else {
            System.out.println("Video \"" + name + "\" not found in inventory.");
        }
    }

    public void receiveRating(String name, int rating) {
        Video v = findVideo(name);
        if (v != null) {
            v.receiveRating(rating);
            System.out.println("Rating \"" + rating + "\" has been mapped to the Video \"" + name + "\".");
        } else {
            System.out.println("Video \"" + name + "\" not found in inventory.");
        }
    }

    public void listInventory() {
        System.out.println("--------------------------------------------------------");
        System.out.println("Video Name | Checkout Status | Rating");
        for (int i = 0; i < count; i++) {
            System.out.println(store[i].getName() + " | " + store[i].getCheckout()
                    + " | " + store[i].getRating());
        }
        System.out.println("--------------------------------------------------------");
    }
}