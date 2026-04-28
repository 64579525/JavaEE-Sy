package cn.edu.zust.se.model;

public class Concern {
    private Integer concernerId;
    private Integer concernedId;

    public Concern() {
    }

    public Concern(Integer concernerId, Integer concernedId) {
        this.concernerId = concernerId;
        this.concernedId = concernedId;
    }

    public Integer getConcernerId() {
        return concernerId;
    }

    public void setConcernerId(Integer concernerId) {
        this.concernerId = concernerId;
    }

    public Integer getConcernedId() {
        return concernedId;
    }

    public void setConcernedId(Integer concernedId) {
        this.concernedId = concernedId;
    }

    @Override
    public String toString() {
        return "Concern{" +
                "concernerId=" + concernerId +
                ", concernedId=" + concernedId +
                '}';
    }
}
