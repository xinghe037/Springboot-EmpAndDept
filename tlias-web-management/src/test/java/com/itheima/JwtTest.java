package com.itheima;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


//测试

public class JwtTest {
//生成JWT令牌 - Jwts.builder()
    @Test
    public void testGenerateJwt(){
        Map<String,Object> dataMap = new HashMap<>();
        dataMap.put("id",1);
        dataMap.put("username","admin");

        //调用 Jwts工具类 的 builder()方法 来构建JWT令牌
        //signWith(alg签名算法，秘钥)
        //签名算法 使用：SignatureAlgorithm.HS256
        //秘钥：将“itheima”进行Base64编码 ->“aXRoZWltYQ==”
        String jwt = Jwts.builder().signWith(SignatureAlgorithm.HS256,"aXRoZWltYQ==")//指定 加密算法 和 密钥

                .addClaims(dataMap)//addClaims()方法 添加自定义信息dataMap，上面声明过dataMap

                //setExpiration（）方法，指定令牌的有效时间
                //currentTimeMillis()当前时间开始，往后一个小时（3600 000毫秒）
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))
                .compact();//compact()方法生成令牌
        System.out.println(jwt);
    }



    //解析JWT令牌 - Jwts.parser()
    @Test
    public void testParseJWT(){
        //定义token对象，接收刚刚生成输出的令牌
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc4MjkxNjA4Mn0.8-MXVPVjVZudGBPx5i407gGxehZKrqomUTy-Vcc4YDI";

        //调用 Jwts工具类 的 parser()方法 来解析JWT令牌
        Claims claims = Jwts.parser()
                //setSigningKey() 中输入的秘钥 要和上面 生成令牌 时一样
                .setSigningKey("aXRoZWltYQ==")//指定秘钥"aXRoZWltYQ=="
                .parseClaimsJws(token)//parseClaimsJws()解析令牌
                .getBody();//获取到令牌中，第二部分的 dataMap自定义信息
        System.out.println(claims);//打印出 dataMap自定义信息
        //只要令牌能成功解析出来，那就是合法的
    }
}
