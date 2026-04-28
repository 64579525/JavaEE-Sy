package cn.edu.zust.se.model;


import java.util.Date;

public class Picture {
    private Integer id;
    private String name;
    private String fname;
    private Integer userId;
    private String intro;
    private String tags;
    private Date uploadTime;
    private Integer clickNum;

    public Picture() {
    }

    public Picture(Integer id, String name, String fname, Integer userId, String intro, String tags, Date uploadTime, Integer clickNum) {
        this.id = id;
        this.name = name;
        this.fname = fname;
        this.userId = userId;
        this.intro = intro;
        this.tags = tags;
        this.uploadTime = uploadTime;
        this.clickNum = clickNum;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getIntro() {
        return intro;
    }

    public void setIntro(String intro) {
        this.intro = intro;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public Date getUploadTime() {
        return uploadTime;
    }

    public void setUploadTime(Date uploadTime) {
        this.uploadTime = uploadTime;
    }

    public Integer getClickNum() {
        return clickNum;
    }

    public void setClickNum(Integer clickNum) {
        this.clickNum = clickNum;
    }

    @Override
    public String toString() {
        return "Picture{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", userId=" + userId +
                ", tags='" + tags + '\'' +
                ", uploadTime=" + uploadTime +
                '}';
    }
}
