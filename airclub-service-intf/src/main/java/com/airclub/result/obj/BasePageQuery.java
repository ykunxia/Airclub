//package com.airclub.result.obj;
//
//import lombok.Data;
//
//@Data
//public class BasePageQuery {
//
//    //当前页
//    private int currentPage = 1;
//
//    //每页显示条数
//    private int pageSize = 10;
//
//    //查询起始位置
//    private int offset;
//
//    public void setCurrentPage(int currentPage) {
//        if (currentPage > 1) {
//            this.currentPage = currentPage;
//        }
//    }
//
//    public void setPageSize(int pageSize) {
//        if (pageSize > 0) {
//            this.pageSize = pageSize;
//        }
//    }
//
//    public int getOffset() {
//        return (this.currentPage - 1) * this.pageSize;
//    }
//}
