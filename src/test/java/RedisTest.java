import redis.clients.jedis.Jedis;

public class RedisTest {

    public static void main(String[] args) {
        // 设置 Redis IP、端口和密码
        String redisHost = "home.magicvector.cn";
        int redisPort = 16379;
        String redisPassword = "Pop888%@jK";

        // 创建 Jedis 实例并设置密码
        try (Jedis jedis = new Jedis(redisHost, redisPort)) {
            jedis.auth(redisPassword);  // 认证
            System.out.println("连接成功：" + jedis.ping());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
