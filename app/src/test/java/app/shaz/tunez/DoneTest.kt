package app.shaz.tunez

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DoneTest {
   @Test fun doneRatingFromFileName ()
   {  assertEquals ("bSt", doneRating ("done_bSt.txt"))
      assertEquals ("new", doneRating (doneName ("new")))
      assertNull (doneRating ("done.txt"))
      assertNull (doneRating ("done_.txt"))
      assertNull (doneRating ("sub/done_a.txt"))
      assertNull (doneRating ("skip.txt"))
   }

   @Test fun splitDoneByRating ()
   {  val m = splitDone (listOf ("A ` x ` a.mp3", "", "Live/B ` y ` bSt.flac",
                                 "C ` z ` a.ogg"))
      assertEquals (setOf ("a", "bSt"), m.keys)
      assertEquals (setOf ("A ` x ` a.mp3", "C ` z ` a.ogg"), m ["a"])
      assertEquals (setOf ("Live/B ` y ` bSt.flac"), m ["bSt"])
   }

   @Test fun interleaveRoundRobin ()
   {  assertEquals (listOf ("a1", "b1", "a2", "b2", "a3"),
         interleave (listOf (listOf ("a1", "a2", "a3"), emptyList (),
                             listOf ("b1", "b2"))))
   }

   @Test fun reAddTailSpreadsNewRating ()
   {  val tail = listOf ("1 ` a.mp3", "2 ` c.mp3", "3 ` a.mp3",
                         "4 ` c.mp3", "5 ` a.mp3")
      assertEquals (listOf ("1 ` a.mp3", "2 ` c.mp3", "x ` b.mp3",
                            "3 ` a.mp3", "4 ` c.mp3", "y ` b.mp3",
                            "5 ` a.mp3"),
         reAddTail (tail, listOf ("x ` b.mp3", "y ` b.mp3")))
      assertEquals (listOf ("x ` b.mp3"),
         reAddTail (emptyList (), listOf ("x ` b.mp3")))
   }
}
