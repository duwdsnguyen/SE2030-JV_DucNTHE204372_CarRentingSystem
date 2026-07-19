package hsf.fucar.entity.account;

import hsf.fucar.entity.customer.Customer;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Account")
@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class Account{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AccountID")
    private Integer accountId;

    @Column(name = "AccountName", nullable = false, length = 100, unique = true)
    private String accountName;

    @Column(name = "Email", nullable = false, length = 200)
    private String email;

    @Column(name = "Password",  nullable = false, length = 200)
    private String password;

    @OneToOne(mappedBy = "account")
    private Customer customer;

    @Column(name = "Role", nullable = false, length = 10)
    private String role;
}
