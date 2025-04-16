package pro.bakoai.apipvittransaction.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pro.bakoai.apipvittransaction.entities.Merchant;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant, Long> {
    @Query("""
    SELECT DISTINCT ao.merchant
    FROM TransactionFinal t
    JOIN t.accountOperation ao
    WHERE t.transactionDate >= :limitDate
    AND ao.merchant.createdAt <= :limitDate
""")
    List<Merchant> findMerchantsWithRecentTransaction(@Param("limitDate") LocalDateTime limitDate);

    @Query("""
    SELECT DISTINCT ao.merchant
    FROM Transaction te
    JOIN te.accountOperation ao
    WHERE te.transactionDate >= :limitDate
    AND ao.merchant.createdAt <= :limitDate
""")
    List<Merchant> findMerchantsWithRecentTransactionEvent(@Param("limitDate") LocalDateTime limitDate);

    @Query("""
    SELECT DISTINCT ao.merchant
    FROM TransactionHistory th
    JOIN th.accountOperation ao
    WHERE th.transactionDate >= :limitDate
    AND ao.merchant.createdAt <= :limitDate
""")
    List<Merchant> findMerchantsWithRecentTransactionHistory(@Param("limitDate") LocalDateTime limitDate);


    @Modifying
    @Query("""
    UPDATE Merchant m
    SET m.active = false
    WHERE m.id NOT IN :activeIds
""")
    void deactivateMerchantsNotIn(@Param("activeIds") List<Long> activeMerchantIds);

}
