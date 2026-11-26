public class Passenger {

    private String name;
    private Integer age;
    private Gender gender;
    private BerthType preferenceBerth;
    private BerthType allocatedBerth;
    private String ticketId;

    public Passenger(String name, Integer age, Gender gender, BerthType preferenceBerth, BerthType allocatedBerth, String ticketId) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.preferenceBerth = preferenceBerth;
        this.allocatedBerth = allocatedBerth;
        this.ticketId = ticketId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public BerthType getPreferenceBerth() {
        return preferenceBerth;
    }

    public void setPreferenceBerth(BerthType preferenceBerth) {
        this.preferenceBerth = preferenceBerth;
    }

    public BerthType getAllocatedBerth() {
        return allocatedBerth;
    }

    public void setAllocatedBerth(BerthType allocatedBerth) {
        this.allocatedBerth = allocatedBerth;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    @Override
    public String toString() {
        return "Passenger{" +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                ", preferenceBerth=" + preferenceBerth +
                ", allocatedBerth=" + allocatedBerth +
                ", ticketId=" + ticketId +
                '}';
    }
}
