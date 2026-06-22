local hashKey = 'snowflake_work_id_key' -- 缓存key
local dataCenterIdKey = 'dataCenterId' -- 数据中心ID
local workIdKey = 'workId' -- 工作机器ID

-- 第一次：key 不存在，初始化为 0,0 并返回
if (redis.call('exists', hashKey) == 0) then
    redis.call('hincrby', hashKey, dataCenterIdKey, 0)
    redis.call('hincrby', hashKey, workIdKey, 0)
    return { 0, 0 }
end

local dataCenterId = tonumber(redis.call('hget', hashKey, dataCenterIdKey)) -- 数据中心ID
local workId = tonumber(redis.call('hget', hashKey, workIdKey)) -- 工作机器ID

local max = 31 -- 5 位最大值 31

-- 两个都到顶了，归零循环
if (dataCenterId == max and workId == max) then
    redis.call('hset', hashKey, dataCenterIdKey, '0')
    redis.call('hset', hashKey, workIdKey, '0')
    resultWorkId = 0
    resultDataCenterId = 0
-- workId 没到顶，workId + 1
elseif (workId ~= max) then
    resultWorkId = redis.call('hincrby', hashKey, workIdKey, 1)
    resultDataCenterId = dataCenterId
-- workId 到顶但 dataCenterId 没到顶，dataCenterId + 1、workId 归零（进位）
elseif (dataCenterId ~= max) then
    resultWorkId = 0
    resultDataCenterId = redis.call('hincrby', hashKey, dataCenterIdKey, 1)
    redis.call('hset', hashKey, workIdKey, '0')
end

return { resultWorkId, resultDataCenterId }