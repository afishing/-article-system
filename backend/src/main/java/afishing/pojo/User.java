package afishing.pojo;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private Integer id;
    private String username;
    private String password;
    private String nickName;
    private String sex;
    private String selfTabloid;
    private String area;
    private String collects;
}
