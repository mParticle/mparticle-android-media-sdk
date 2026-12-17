package com.mparticle

import com.mparticle.media.MediaAdSummary
import com.mparticle.media.MediaSegmentSummary
import com.mparticle.media.MediaSession
import com.mparticle.media.events.*
import com.mparticle.testutils.RandomUtils
import junit.framework.Assert.*
import org.junit.Assert.assertNotEquals
import org.junit.Test
import java.lang.reflect.Method
import java.util.*
import kotlin.math.absoluteValue


class MediaSessionTest  {
    private val random = Random()
    private val randomUtils = RandomUtils()

    @Test
    fun testCallbackInvoke() {
        val mparticle = MockMParticle()

        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
            streamType = StreamType.LIVE_STREAM
            contentType = ContentType.VIDEO

            logMediaEvents = random.nextBoolean()
            logMPEvents = random.nextBoolean()
        }

        var lastMediaEvent: MediaEvent? = null
        mediaSession.mediaEventListener = {
            assertNull(lastMediaEvent)
            lastMediaEvent = it
        }

        afterLogApiInvoked(mediaSession) { method ->
            assertNotNull(lastMediaEvent)
            lastMediaEvent = null
        }
    }

    @Test
    fun testLogOnlyMPEvents() {
        val mparticle = MockMParticle()

        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
            streamType = StreamType.LIVE_STREAM
            contentType = ContentType.VIDEO

            logMediaEvents = false
            logMPEvents = true
        }

        afterLogApiInvoked(mediaSession) { method ->
            if (method.name != "logPlayheadPosition") {
                assertTrue(method.toString(), mparticle.loggedEvents.size >= 1)
                assertTrue(mparticle.loggedEvents.any { it is MPEvent && it.eventType == MParticle.EventType.Media })
                mparticle.loggedEvents.clear()
            }
        }
    }

    @Test
    fun testLogOnlyMedia() {
        val mparticle = MockMParticle()

        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
            streamType = StreamType.LIVE_STREAM
            contentType = ContentType.VIDEO

            logMediaEvents = true
            logMPEvents = false
        }

        afterLogApiInvoked(mediaSession) { method ->
            assertTrue(method.toString(), mparticle.loggedEvents.size >= 1)
            assertTrue(mparticle.loggedEvents.any { it is MediaEvent })
            mparticle.loggedEvents.clear()
        }
    }

    @Test
    fun testAllMediaEventsHaveMediaContent() {
        val mparticle = MockMParticle()

        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId = "123"
            duration = 1000
            streamType = StreamType.LIVE_STREAM
            contentType = ContentType.VIDEO
        }

        afterLogApiInvoked (mediaSession) { method ->
            assertTrue(method.toString(), mparticle.loggedEvents.size >= 1)

            val event = mparticle.loggedEvents[0] as MediaEvent?

            assertNotNull(event!!.mediaContent)
            assertEquals(mediaSession.title, event.mediaContent.name)
            assertEquals(mediaSession.duration, event.mediaContent.duration)
            assertEquals(mediaSession.mediaContentId, event.mediaContent.contentId)
            assertEquals(mediaSession.contentType, event.mediaContent.contentType)
            assertEquals(mediaSession.streamType, event.mediaContent.streamType)

            mparticle.loggedEvents.clear()
        }
    }

    @Test
    fun testAllMediaEventsHavePlayheadPosition() {
        val mparticle = MockMParticle()


        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId = "123"
            duration = 1000
            streamType = StreamType.LIVE_STREAM
            contentType = ContentType.VIDEO
        }


        var currentPlayhead = 0L

        fun updateRandomPlayhead() {
            currentPlayhead = random.nextLong().absoluteValue
            mediaSession.logPlayheadPosition(currentPlayhead)
        }

        updateRandomPlayhead()

        afterLogApiInvoked (mediaSession) { method ->
            assertTrue(method.toString(), mparticle.loggedEvents.size >= 2)
            assertTrue(mparticle.loggedEvents.any { it.isPlayheadEvent() })
            if (method.name != "logPlayheadPosition") {
                //if the method is NOT logPlayhead, both logged events should have the proper playhead position
                assertTrue(mparticle.loggedEvents.any { !it.isPlayheadEvent() })
                assertTrue(method.toString(), mparticle.loggedEvents.all { (it as? MediaEvent)?.playheadPosition?.equals(currentPlayhead) ?: true })
            } else {
                //if the method is logPlayhead, just make sure the first event (the one called from this method) has the proper playhead
                // ..the one called from afterLogApiInvoked will have a random value
                assertTrue(method.toString(), (mparticle.loggedEvents[0] as MediaEvent).playheadPosition == currentPlayhead)
            }
            mparticle.loggedEvents.clear()
            updateRandomPlayhead()
        }
    }

    @Test
    fun reallyExplicitMakeSureLogPlayheadEventsAreNeverLoggedAsMPEventTest() {
        val mparticle = MockMParticle()

        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
            streamType = StreamType.LIVE_STREAM
            contentType = ContentType.VIDEO

            logMediaEvents = false
            logMPEvents = true
        }

        mediaSession.logPlayheadPosition(1L)
        assertEquals(0, mparticle.loggedEvents.size)

        mediaSession.logPlayheadPosition(random.nextLong())
        assertEquals(0, mparticle.loggedEvents.size)

        mediaSession.logPlayheadPosition(random.nextLong())
        assertEquals(0, mparticle.loggedEvents.size)

        mediaSession.logPlayheadPosition(random.nextLong())
        assertEquals(0, mparticle.loggedEvents.size)

        mediaSession.logPlayheadPosition(random.nextLong())
        assertEquals(0, mparticle.loggedEvents.size)
    }

    @Test
    fun attributesTest() {
        val mediaSession = MediaSession.builder {
            contentType = randomUtils.getAlphaNumericString(50)
            streamType = randomUtils.getAlphaNumericString(50)
            duration = random.nextLong().absoluteValue
            mediaContentId = randomUtils.getAlphaNumericString(50)
            title = randomUtils.getAlphaNumericString(50)
        }

        var attributes = mediaSession.attributes
        assertEquals(5, attributes.size)

        fun testSessionMediaContentAttributes() {
            assertEquals(mediaSession.mediaContentId, attributes[MediaAttributeKeys.CONTENT_ID])
            assertEquals(mediaSession.title, attributes[MediaAttributeKeys.TITLE])
            assertEquals(mediaSession.duration, attributes[MediaAttributeKeys.DURATION])
            assertEquals(mediaSession.contentType, attributes[MediaAttributeKeys.CONTENT_TYPE])
            assertEquals(mediaSession.streamType, attributes[MediaAttributeKeys.STREAM_TYPE])
        }
        testSessionMediaContentAttributes()

        val testAttributes = HashMap<String, Any?>()
        testAttributes["CustomAttributeKey"] = "CustomAttributeValue"
        mediaSession.mediaSessionAttributes = testAttributes

        mediaSession.logMediaSessionStart()
        attributes = mediaSession.attributes
        assertEquals(7, attributes.size)
        assertNotNull(attributes[MediaAttributeKeys.MEDIA_SESSION_ID])
        assertEquals(testAttributes["CustomAttributeKey"], attributes["CustomAttributeKey"])

        mediaSession.logPlayheadPosition(10L)

        attributes = mediaSession.attributes
        assertEquals(8, attributes.size)
        assertEquals(10L, attributes[MediaAttributeKeys.PLAYHEAD_POSITION])

        //make sure no other Media Sessions are started
        afterLogApiInvoked(mediaSession) {}


        attributes = mediaSession.attributes
        assertEquals(8, attributes.size)
        assertNotNull(attributes[MediaAttributeKeys.PLAYHEAD_POSITION])
        assertNotNull(attributes[MediaAttributeKeys.MEDIA_SESSION_ID])
    }

    /**
     * test to make sure that Option's customAttributes and currentPlayPosition are accepted for each "log" method,
     * and applied uniformly
     */
    @Test
    fun optionsMPEventTest() {
        val mparticle = MockMParticle()

        val mediaSession = MediaSession.builder(mparticle) {
            contentType = randomUtils.getAlphaNumericString(50)
            streamType = randomUtils.getAlphaNumericString(50)
            duration = random.nextLong().absoluteValue
            mediaContentId = randomUtils.getAlphaNumericString(50)
            title = randomUtils.getAlphaNumericString(50)
        }
        val options = Options().apply {
            currentPlayheadPosition = random.nextLong()
            customAttributes = mapOf(
                "testKey1" to "testValue1",
                "testKey2" to "testValue2")
        }
        afterLogApiInvoked(mediaSession, options) {
            if (it.name != "logPlayheadPosition") {
                assertTrue(it.toString(), mparticle.loggedEvents.size >= 1)
                val event = mparticle.loggedEvents[0] as MediaEvent
                if (event.customAttributes?.containsKey("testKey1") == false) {
                    println("hi")
                }
                assertTrue(it.toString(), event.customAttributes?.containsKey("testKey1") ?: false)
                assertTrue(it.toString(), event.customAttributes?.get("testKey1") == "testValue1")
                assertTrue(it.toString(), event.customAttributes?.containsKey("testKey2") ?: false)
                assertTrue(it.toString(), event.customAttributes?.get("testKey2") == "testValue2")

                assertEquals(options.currentPlayheadPosition, mediaSession.currentPlayheadPosition)
            }
                mparticle.loggedEvents.clear()
        }
    }

    @Test
    fun qosTest() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
            streamType = StreamType.LIVE_STREAM
            contentType = ContentType.VIDEO

            logMediaEvents = random.nextBoolean()
            logMPEvents = random.nextBoolean()
        }

        var qos: MediaQoS? = null
        mediaSession.mediaEventListener = { qos = it.qos }

        //test empty QoS, should remain all null
        mediaSession.logQos { }

        assertNotNull(qos)
        assertNull(qos?.startupTime)
        assertNull(qos?.bitRate)
        assertNull(qos?.fps)
        assertNull(qos?.droppedFrames)
        qos = null

        //test single QoS value, all others should remain null since they've never been set
        val singleTestQos = MediaQoS(fps = 5)
        mediaSession.logQos(singleTestQos)
        assertNotNull(qos)
        assertNull(qos?.startupTime)
        assertNull(qos?.bitRate)
        assertEquals(qos?.fps, singleTestQos.fps)
        assertNull(qos?.droppedFrames)

        //test update whole object, overwrite everything
        val fullTestQos = MediaQoS(startupTime = 1, bitRate = 2, fps = 3, droppedFrames = 4)
        mediaSession.logQos(fullTestQos)

        assertNotNull(qos)
        assertEquals(qos?.startupTime, fullTestQos.startupTime)
        assertEquals(qos?.bitRate, fullTestQos.bitRate)
        assertEquals(qos?.fps, fullTestQos.fps)
        assertEquals(qos?.droppedFrames, fullTestQos.droppedFrames)
        qos = null

        //test empty object when all fields are already set, should send all existing values
        mediaSession.logQos { }

        assertNotNull(qos)
        assertEquals(qos?.startupTime, fullTestQos.startupTime)
        assertEquals(qos?.bitRate, fullTestQos.bitRate)
        assertEquals(qos?.fps, fullTestQos.fps)
        assertEquals(qos?.droppedFrames, fullTestQos.droppedFrames)
        qos = null

        //test partial object when all fields are already set, should update fields included and send existing values for the rest
        val partialTestQos = MediaQoS(startupTime = 5, fps = 6)
        mediaSession.logQos(partialTestQos)
        assertNotNull(qos)
        assertEquals(qos?.startupTime, partialTestQos.startupTime)
        assertEquals(qos?.bitRate, fullTestQos.bitRate)
        assertEquals(qos?.fps, partialTestQos.fps)
        assertEquals(qos?.droppedFrames, fullTestQos.droppedFrames)
    }

    @Test
    fun `test MPEvents built from MediaSession have proper EventType`() {
        val mparticle = MockMParticle()
        val mediaSessionMPEvent = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
            streamType = StreamType.LIVE_STREAM
            contentType = ContentType.VIDEO

            logMediaEvents = random.nextBoolean()
            logMPEvents = random.nextBoolean()
        }.buildMPEvent("some name", null)
        assertEquals(MParticle.EventType.Media, mediaSessionMPEvent.eventType)

    }

    private fun afterLogApiInvoked(mediaSession: MediaSession, options: Options? = null, onEvent: (Method) -> Unit) {
        val methods = ArrayList<Method>()
        for (method in MediaSession::class.java.methods) {
            if (method.name != "logCustomEvent" && method.name.startsWith("log") && !method.name.endsWith("\$default")) {
                methods.add(method)
            }
        }

        for (method in methods) {
            if (Arrays.asList(*method.parameterTypes).contains(Function1::class.java)) {
                continue
            }
            val arguments = arrayOfNulls<Any>(method.parameterTypes.size)
            var i = 0
            for (type in method.parameterTypes) {
                if (type == Long::class.java || type == Long::class.javaPrimitiveType) {
                    arguments[i] = random.nextLong()
                } else if (type == String::class.java) {
                    arguments[i] = UUID.randomUUID().toString()
                } else if (type == Int::class.java || type == Int::class.javaPrimitiveType) {
                    arguments[i] = random.nextInt()
                } else if (type == Double::class.java || type == Double::class.javaPrimitiveType) {
                    arguments[i] = random.nextDouble()
                } else if (type == MediaAd::class.java) {
                    arguments[i] = MediaAd()
                } else if (type == MediaAdBreak::class.java) {
                    arguments[i] = MediaAdBreak()
                } else if (type == MediaSegment::class.java) {
                    arguments[i] = MediaSegment()
                } else if (type == MediaQoS::class.java) {
                    arguments[i] = MediaQoS()
                } else if (type == Options::class.java) {
                    arguments[i] = options
                } else if (type == Map::class.java) {
                    arguments[i] = RandomUtils.getInstance().getRandomAttributes(6, false)
                } else {
                    throw RuntimeException("unknown type: " + type.name + "\nmethod: " + method.toString())
                }
                i++
            }
            try {
                if (arguments.size == 0) {
                    method.invoke(mediaSession)
                } else {
                    method.invoke(mediaSession, *arguments)
                }
            } catch (e: Exception) {
                throw e;
            }
            onEvent(method)
        }
    }

    @Test
    fun testLogAd() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
        }

        val events = mutableListOf<MediaEvent>()
        mediaSession.mediaEventListener = { event ->
            events.add(event)
        }

        //test with java interface methods
        mediaSession.logAdBreakStart(MediaAdBreak().apply { id = "adbreak 1" })
        mediaSession.logAdStart(MediaAd().apply { id = "ad 1" })
        mediaSession.logAdClick()
        mediaSession.logAdEnd()
        mediaSession.logAdBreakEnd()

        //test with kotlin interface methods (overloads)
        mediaSession.logAdBreakStart {
            id = "adbreak 2"
        }
        mediaSession.logAdStart {
            id = "ad 2"
        }
        mediaSession.logAdClick()
        mediaSession.logAdEnd()
        mediaSession.logAdBreakEnd()

        assertEquals(10, events.size)
        events.forEach {
            it.mediaContent.apply {
                assertEquals("hello", name)
                assertEquals("123", contentId)
                assertEquals(1000L, duration)
            }
        }
        events[0].assertTrue { it.eventName == MediaEventName.AD_BREAK_START && it.adBreak!!.id == "adbreak 1" }
        events[1].assertTrue { it.eventName == MediaEventName.AD_START && it.mediaAd!!.id == "ad 1" }
        events[2].assertTrue { it.eventName == MediaEventName.AD_CLICK && it.mediaAd!!.id == "ad 1" }
        events[3].assertTrue { it.eventName == MediaEventName.AD_END }
        events[4].assertTrue { it.eventName == MediaEventName.AD_BREAK_END }
        events[5].assertTrue { it.eventName == MediaEventName.AD_BREAK_START && it.adBreak!!.id == "adbreak 2" }
        events[6].assertTrue { it.eventName == MediaEventName.AD_START && it.mediaAd!!.id == "ad 2" }
        events[7].assertTrue { it.eventName == MediaEventName.AD_CLICK && it.mediaAd!!.id == "ad 2" }
        events[8].assertTrue { it.eventName == MediaEventName.AD_END }
        events[9].assertTrue { it.eventName == MediaEventName.AD_BREAK_END}
    }

    @Test
    fun testLogSegmentSummary() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
        }

        val events = mutableListOf<MediaEvent>()
        mediaSession.mediaEventListener = { event ->
            events.add(event)
        }

        mediaSession.logSegmentStart{}

        mediaSession.logSegmentEnd()
        assertEquals(2, events.size)
        events.forEach {
            it.mediaContent.apply {
                assertEquals("hello", name)
                assertEquals("123", contentId)
                assertEquals(1000L, duration)
            }
        }
        assertNotNull(mparticle.loggedEvents[2].customAttributes)
        assertNotNull(mparticle.loggedEvents[2].customAttributes?.get("content_id"))
        assertEquals("123",mparticle.loggedEvents[2].customAttributes?.get("content_id"))
    }

    @Test
    fun testLogSegmentSummary_When_Content_ID_IS_NULL() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            duration =1000
        }

        val events = mutableListOf<MediaEvent>()
        mediaSession.mediaEventListener = { event ->
            events.add(event)
        }

        mediaSession.logSegmentStart{}

        mediaSession.logSegmentEnd()
        assertEquals(2, events.size)
        events.forEach {
            it.mediaContent.apply {
                assertEquals("hello", name)
                assertEquals(1000L, duration)
            }
        }
        assertNotNull(mparticle.loggedEvents[2].customAttributes)
        assertNotNull(mparticle.loggedEvents[2].customAttributes?.get("content_id"))
        assertEquals("",mparticle.loggedEvents[2].customAttributes?.get("content_id"))
    }

    fun BaseEvent.isPlayheadEvent(): Boolean {
        return if (this is MediaEvent) {
            eventName == MediaEventName.UPDATE_PLAYHEAD_POSITION
        } else {
            false
        }
    }

    inner class MockMParticle : MParticle() {
        var loggedEvents: MutableList<BaseEvent> = ArrayList()

        override fun logEvent(baseEvent: BaseEvent) {
            loggedEvents.add(baseEvent)
        }
    }

    @Test
    fun testMediaTimeSpent() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
        }

        // logPlay is triggered to start media content time tracking.
        mediaSession.logPlay()
        // 1s delay added to account for the time spent on media content.
        Thread.sleep(1000)
        mediaSession.logPause()
        // Another 1s delay added after logPause is triggered to
        // account for time spent on media session (total = 2s).
        Thread.sleep(1000)

        // mediaTimeSpent should be = 2s even though the last media event logged was 1s ago
        val testTimeSpent = mediaSession.mediaTimeSpent
        assertEquals(2.0, testTimeSpent, 0.5)
    }

    @Test
    fun testLogMediaContentEnd() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
        }

        // logPlay is triggered to start media content time tracking.
        mediaSession.logPlay()
        // 1s delay added to account for the time spent on media content.
        Thread.sleep(1000)
        mediaSession.logMediaContentEnd()
        // Another 1s delay added after logMediaContentEnd is triggered to
        // account for time spent on media session (total = 2s).
        Thread.sleep(1000)
        mediaSession.logMediaSessionEnd()

        val testContentTimeSpent = mediaSession.mediaContentTimeSpent
        val testTimeSpent = mediaSession.mediaTimeSpent

        assertNotEquals(testContentTimeSpent, testTimeSpent)
        assertEquals(1.0, testContentTimeSpent, 0.5)
        assertEquals(2.0, testTimeSpent, 0.5)
    }

    @Test
    fun testLogPause() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
        }

        // logPlay is triggered to start media content time tracking.
        mediaSession.logPlay()
        // 1s delay added to account for the time spent on media content.
        Thread.sleep(1000)
        mediaSession.logPause()
        // Another 1s delay added after logPause is triggered to
        // account for time spent on media session (total = 2s).
        Thread.sleep(1000)
        mediaSession.logMediaSessionEnd()

        val testContentTimeSpent = mediaSession.mediaContentTimeSpent
        val testTimeSpent = mediaSession.mediaTimeSpent

        assertNotEquals(testContentTimeSpent, testTimeSpent)
        assertEquals(1.0, testContentTimeSpent, 0.5)
        assertEquals(2.0, testTimeSpent, 0.5)
    }

    @Test
    fun testLogAdSummary() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
        }

        val events = mutableListOf<MediaEvent>()
        mediaSession.mediaEventListener = { event ->
            events.add(event)
        }
        mediaSession.logAdStart {  }
        mediaSession.logAdBreakStart {
            id = "123456"
            title = "TestADBREAk"
        }
        mediaSession.logAdEnd()
        mediaSession.logAdBreakEnd()
        assertEquals(4, events.size)
        events.forEach {
            it.mediaContent.apply {
                assertEquals("hello", name)
                assertEquals("123", contentId)
                assertEquals(1000L, duration)
            }
        }
        assertNotNull(mparticle.loggedEvents[3].customAttributes)
        assertNotNull(mparticle.loggedEvents[3].customAttributes?.get("ad_break_id"))
        assertEquals("123456",mparticle.loggedEvents[3].customAttributes?.get("ad_break_id"))
    }

    @Test
    fun testLogAdSummary_When_Break_ID_IS_NULL() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
        }

        val events = mutableListOf<MediaEvent>()
        mediaSession.mediaEventListener = { event ->
            events.add(event)
        }
        mediaSession.logAdStart {  }
        mediaSession.logAdBreakStart {
            title = "TestADBREAk"
        }
        mediaSession.logAdEnd()
        mediaSession.logAdBreakEnd()
        assertEquals(4, events.size)
        events.forEach {
            it.mediaContent.apply {
                assertEquals("hello", name)
                assertEquals("123", contentId)
                assertEquals(1000L, duration)
            }
        }
        assertNotNull(mparticle.loggedEvents[3].customAttributes)
        assertNull(mparticle.loggedEvents[3].customAttributes?.get("ad_break_id"))
    }

    @Test
    fun testExcludeAdBreaksFromContentTime_Default_Disabled_IncludesAdTime() {
        val mparticle = MockMParticle()
        val events = mutableListOf<MediaEvent>()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
            excludeAdBreaksFromContentTime = false
        }
        mediaSession.mediaEventListener = { events.add(it) }

        mediaSession.logPlay()
        Thread.sleep(1000)
        mediaSession.logAdBreakStart {
            id = "break-1"
        }
        Thread.sleep(1000) 
        mediaSession.logPause()
        mediaSession.logAdBreakEnd()


        val contentTime = mediaSession.mediaContentTimeSpent
        assertEquals(2.0, contentTime, 0.2)

        val playCount = events.count { it.eventName == MediaEventName.PLAY }
        val pauseCount = events.count { it.eventName == MediaEventName.PAUSE }
        assertEquals(1, playCount)
        assertEquals(1, pauseCount)
    }

    @Test
    fun testExcludeAdBreaksFromContentTime_Enabled_ExcludesAdTime() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
            excludeAdBreaksFromContentTime = true
        }

        mediaSession.logPlay()
        Thread.sleep(1000)
        mediaSession.logAdBreakStart {
            id = "break-2"
        }
        Thread.sleep(1000)
        mediaSession.logAdBreakEnd()
        mediaSession.logPause()

        val contentTime = mediaSession.mediaContentTimeSpent
        assertEquals(1.0, contentTime, 0.2)
    }

    @Test
    fun testExcludeAdBreaksFromContentTime_UserPausesMidAd_ThenAdBreakEnds() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId ="123"
            duration =1000
            excludeAdBreaksFromContentTime = true
        }

        mediaSession.logPlay()
        Thread.sleep(1000)

        mediaSession.logAdBreakStart {
            id = "break-3"
        }
        Thread.sleep(1000)

        mediaSession.logPause()

        mediaSession.logAdBreakEnd()

        val contentTime = mediaSession.mediaContentTimeSpent
        assertEquals(1.0, contentTime, 0.2)
    }

    @Test
    fun testLogSegmentStartWithPrebuiltSegmentRecordsSummaryAndTotal() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId = "123"
            duration = 1000
        }

        val prebuiltSegment = MediaSegment(
            title = "Chapter 1",
            index = 1,
            duration = 60000L
        )
        mediaSession.logSegmentStart(prebuiltSegment)
        mediaSession.logSegmentEnd()

        assertEquals(1, mediaSession.mediaSessionSegmentTotal)
        assertNotNull(prebuiltSegment.segmentStartTimestamp)
        val summary = mparticle.loggedEvents
            .filterIsInstance<MPEvent>()
            .single { it.eventName == MediaSegmentSummary }
        assertEquals("Chapter 1", summary.customAttributes?.get("segment_title"))
        assertEquals("1", summary.customAttributes?.get("segment_index"))
        assertEquals("true", summary.customAttributes?.get("segment_completed"))
        assertEquals("false", summary.customAttributes?.get("segment_skipped"))

        mediaSession.logSegmentStart(prebuiltSegment)
        mediaSession.logSegmentSkip()
        val replaySummary = mparticle.loggedEvents
            .filterIsInstance<MPEvent>()
            .filter { it.eventName == MediaSegmentSummary }
            .last()
        assertEquals("false", replaySummary.customAttributes?.get("segment_completed"))
        assertEquals("true", replaySummary.customAttributes?.get("segment_skipped"))

        mediaSession.logSegmentStart {
            title = "Chapter 2"
            index = 2
        }
        mediaSession.logSegmentSkip()
        assertEquals(3, mediaSession.mediaSessionSegmentTotal)
    }

    @Test
    fun testSubSecondElapsedTimesPreserveFractionalSeconds() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId = "123"
            duration = 1000
        }

        Thread.sleep(250)
        val subSecondSessionTime = mediaSession.mediaTimeSpent
        assertTrue(
            "Expected sub-second fractional mediaTimeSpent, got $subSecondSessionTime",
            subSecondSessionTime >= 0.15 && subSecondSessionTime % 1.0 != 0.0
        )

        mediaSession.logPlay()
        Thread.sleep(250)
        mediaSession.logPause()
        val afterPause = mediaSession.mediaContentTimeSpent
        assertTrue(
            "Expected fractional content time after pause, got $afterPause",
            afterPause >= 0.15
        )

        mediaSession.logPlay()
        Thread.sleep(250)
        mediaSession.logMediaContentEnd()
        val contentEndDelta = mediaSession.mediaContentTimeSpent - afterPause
        assertTrue(
            "Expected fractional content time delta on content end, got $contentEndDelta",
            contentEndDelta >= 0.15
        )

        mediaSession.logAdStart { id = "ad-1" }
        Thread.sleep(250)
        mediaSession.logAdEnd()
        val afterAdEnd = mediaSession.mediaTotalAdTimeSpent
        assertTrue(
            "Expected fractional ad time after ad end, got $afterAdEnd",
            afterAdEnd >= 0.15
        )

        mediaSession.logAdStart { id = "ad-2" }
        Thread.sleep(250)
        mediaSession.logAdSkip()
        val adSkipDelta = mediaSession.mediaTotalAdTimeSpent - afterAdEnd
        assertTrue(
            "Expected fractional ad time delta on ad skip, got $adSkipDelta",
            adSkipDelta >= 0.15
        )

        mediaSession.logSegmentStart(MediaSegment(title = "Short", index = 0))
        Thread.sleep(250)
        mediaSession.logSegmentEnd()
        val segmentSummary = mparticle.loggedEvents
            .filterIsInstance<MPEvent>()
            .single { it.eventName == MediaSegmentSummary }
        val segmentTime = (segmentSummary.customAttributes?.get("media_segment_time_spent") as? String)?.toDouble()
        assertNotNull(segmentTime)
        assertTrue(
            "Expected fractional segment time, got $segmentTime",
            segmentTime!! >= 0.15
        )
    }

    @Test
    fun testLogAdSkipSummaryIncludesAdBreakId() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId = "123"
            duration = 1000
        }

        mediaSession.logAdBreakStart {
            id = "break-skip-1"
            title = "Midroll"
        }
        mediaSession.logAdStart {
            id = "ad-skip-1"
            title = "Skippable Ad"
        }
        mediaSession.logAdSkip()
        mediaSession.logAdBreakEnd()

        val summary = mparticle.loggedEvents
            .filterIsInstance<MPEvent>()
            .single { it.eventName == MediaAdSummary }
        assertEquals("break-skip-1", summary.customAttributes?.get("ad_break_id"))
        assertEquals("true", summary.customAttributes?.get("ad_skipped"))
        assertEquals("false", summary.customAttributes?.get("ad_completed"))

        mediaSession.logAdStart {
            id = "ad-standalone"
        }
        mediaSession.logAdSkip()
        val standaloneSummary = mparticle.loggedEvents
            .filterIsInstance<MPEvent>()
            .filter { it.eventName == MediaAdSummary }
            .last()
        assertNull(standaloneSummary.customAttributes?.get("ad_break_id"))
    }

    @Test
    fun testLogAdEndAfterAdBreakEndRetainsBreakId() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId = "123"
            duration = 1000
        }

        mediaSession.logAdBreakStart {
            id = "break-early-end"
        }
        mediaSession.logAdStart {
            id = "ad-1"
        }
        mediaSession.logAdBreakEnd()
        mediaSession.logAdEnd()

        val summary = mparticle.loggedEvents
            .filterIsInstance<MPEvent>()
            .single { it.eventName == MediaAdSummary }
        assertEquals("break-early-end", summary.customAttributes?.get("ad_break_id"))
    }

    @Test
    fun testLogAdSkipSummaryWhenBreakIdIsNull() {
        val mparticle = MockMParticle()
        val mediaSession = MediaSession.builder(mparticle) {
            title = "hello"
            mediaContentId = "123"
            duration = 1000
        }

        mediaSession.logAdBreakStart {
            title = "Midroll Without Id"
        }
        mediaSession.logAdStart {
            id = "ad-skip-2"
        }
        mediaSession.logAdSkip()
        mediaSession.logAdBreakEnd()

        val summary = mparticle.loggedEvents
            .filterIsInstance<MPEvent>()
            .single { it.eventName == MediaAdSummary }
        assertNull(summary.customAttributes?.get("ad_break_id"))
        assertEquals("true", summary.customAttributes?.get("ad_skipped"))
    }
}

fun <T: Any> T.assertTrue(assertion: (T) -> Boolean) {
    assertion(this)
}