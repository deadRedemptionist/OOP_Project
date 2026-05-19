package com.papei.library.contracts;

import com.papei.library.model.LibraryItem;
import com.papei.library.model.Member;

public interface Borrowable {

    default boolean borrowTo(Member a_member, LibraryItem a_item) {
        if (a_member.getLoansLeft() >= 1 && a_item.getIsAvailable()) {
            a_member.setLoansLeft(a_member.getLoansLeft() - 1);
            a_item.setIsAvailable(false);
            return true;
        }
        System.out.println("Member cannot loan any more items or item is not available");
        return false;
    }

    default boolean returnFrom(Member a_member, LibraryItem a_item) {
        a_member.setLoansLeft(a_member.getLoansLeft() + 1);
        a_item.setIsAvailable(true);
        return true;
    }

}
