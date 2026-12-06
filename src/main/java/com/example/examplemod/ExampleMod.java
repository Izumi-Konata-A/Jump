// 1. 基于事件触发（例如，在接收到Velocity事件时）
onVelocityEvent(Vec3 knockback) {
    // 2. 概率性触发检查（例如，40%的概率执行）
    if (Random.nextInt(100) >= 40) {
        return; // 60%的概率直接放弃，模拟失误
    }

    // 3. 随机化延迟（例如，1到3个tick之间随机）
    int randomDelay = 1 + Random.nextInt(3); 

    // 4. 安排跳跃任务
    scheduleJumpAfterTicks(randomDelay, () -> {
        // 额外的安全检查：确保玩家在地面，且未处于其他会干扰的状态（如跳跃提升效果）
        if (player.onGround() && !player.hasEffect(JUMP_BOOST)) {
            player.jumpFromGround(); // 使用原版API，不修改任何底层字段
        }
    });
}
