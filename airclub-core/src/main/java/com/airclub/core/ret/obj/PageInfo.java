//package com.airclub.core.ret.obj;
//
//import java.io.Serializable;
//import java.util.List;
//
//public final class PageInfo<T> implements Serializable {
//
//    private static final long serialVersionUID = 4472392396012234545L;
//
//    //默认分页大小
//    private final int default_pageSize = 10;
//
//    //默认当前页
//    private final int default_currentPage = 1;
//
//    //当前页
//    private int currentPage;
//
//    //每页显示条数
//    private int pageSize;
//
//    //总页数
//    private int totalPage;
//
//    //总记录数
//    private int totalRecord;
//
//    //分页数据
//    private List<T> dataList;
//
//    private PageInfo() {
//
//    }
//
//    private PageInfo(final int pageSize, final int page, final int totalRecord) {
//        this.pageSize = (pageSize == 0 ? default_pageSize : pageSize);
//        this.totalRecord = totalRecord;
//        setTotalPage();
//        setCurrentPage(page == 0 ? default_currentPage : page);
//
//    }
//
//    public static PageInfo newPageInfo(final int pageSize, final int page, final int totalRecord) {
//        return new PageInfo(pageSize, page, totalRecord);
//    }
//
//    public void setCurrentPage(int page) {
//
//        currentPage = page;
//
//        if (currentPage < 1) {
//            currentPage = 1;
//        }
//        if (totalPage > 0 && currentPage > totalPage) {
//            currentPage = totalPage;
//        }
//    }
//
//    private void setTotalPage() {
//        if (totalRecord % pageSize == 0) {
//            totalPage = totalRecord / pageSize;
//        }
//        else {
//            totalPage = totalRecord / pageSize + 1;
//        }
//    }
//
//    public int getCurrentPage() {
//        return currentPage;
//    }
//
//    public int getPageSize() {
//        return pageSize;
//    }
//
//    public void setPageSize(int pageSize) {
//        this.pageSize = pageSize;
//    }
//
//    public int getTotalPage() {
//        return totalPage;
//    }
//
//    public void setTotalPage(int totalPage) {
//        this.totalPage = totalPage;
//    }
//
//    public int getTotalRecord() {
//        return totalRecord;
//    }
//
//    public void setTotalRecord(int totalRecord) {
//        this.totalRecord = totalRecord;
//    }
//
//    public List<T> getDataList() {
//        return dataList;
//    }
//
//    public void setDataList(List<T> dataList) {
//        this.dataList = dataList;
//    }
//}
