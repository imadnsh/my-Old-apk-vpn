.class public final Lcom/adapty/internal/data/cache/CacheRepository;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/data/cache/CacheRepository$WhenMappings;,
        Lcom/adapty/internal/data/cache/CacheRepository$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00aa\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0010\t\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0008\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008$\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u0000 \u0086\u00022\u00020\u0001:\u0002\u0086\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u001b\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0019\u0010!\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020 0\u001f0\u001e\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010#\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008#\u0010$J\u0015\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0017\u00a2\u0006\u0004\u0008&\u0010\'J\r\u0010(\u001a\u00020\u0017\u00a2\u0006\u0004\u0008(\u0010$J\u000f\u0010)\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008)\u0010$J\u000f\u0010+\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\u0008+\u0010,J\u001d\u0010.\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010*0-\u00a2\u0006\u0004\u0008.\u0010/J\u0017\u00101\u001a\u00020\u00142\u0008\u00100\u001a\u0004\u0018\u00010*\u00a2\u0006\u0004\u00081\u00102J\r\u00103\u001a\u00020\u0014\u00a2\u0006\u0004\u00083\u00104J\r\u00105\u001a\u00020\u0017\u00a2\u0006\u0004\u00085\u0010$J\u000f\u00106\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u00086\u00107J\u0015\u00108\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010:\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008:\u0010$J!\u0010=\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00172\n\u0008\u0002\u0010<\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008=\u0010>J\r\u0010@\u001a\u00020?\u00a2\u0006\u0004\u0008@\u0010AJ\u0015\u0010C\u001a\u00020\u00142\u0006\u0010B\u001a\u00020?\u00a2\u0006\u0004\u0008C\u0010DJ\u000f\u0010E\u001a\u0004\u0018\u00010?\u00a2\u0006\u0004\u0008E\u0010FJ\u0015\u0010H\u001a\u00020\u00142\u0006\u0010G\u001a\u00020?\u00a2\u0006\u0004\u0008H\u0010DJ\r\u0010J\u001a\u00020I\u00a2\u0006\u0004\u0008J\u0010KJ\u0015\u0010M\u001a\u00020\u00142\u0006\u0010L\u001a\u00020I\u00a2\u0006\u0004\u0008M\u0010NJ\r\u0010O\u001a\u00020I\u00a2\u0006\u0004\u0008O\u0010KJ\u0015\u0010P\u001a\u00020\u00142\u0006\u0010L\u001a\u00020I\u00a2\u0006\u0004\u0008P\u0010NJ\r\u0010Q\u001a\u00020I\u00a2\u0006\u0004\u0008Q\u0010KJ\u0015\u0010R\u001a\u00020\u00142\u0006\u0010L\u001a\u00020I\u00a2\u0006\u0004\u0008R\u0010NJ\r\u0010S\u001a\u00020I\u00a2\u0006\u0004\u0008S\u0010KJ\u0015\u0010T\u001a\u00020\u00142\u0006\u0010L\u001a\u00020I\u00a2\u0006\u0004\u0008T\u0010NJ\r\u0010U\u001a\u00020\u0014\u00a2\u0006\u0004\u0008U\u00104J\u000f\u0010V\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\u0008V\u0010WJ\u0017\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010X\u001a\u00020\u0017\u00a2\u0006\u0004\u0008Z\u0010[J#\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0001\u0018\u00010]2\u0006\u0010\\\u001a\u00020\u0017\u00a2\u0006\u0004\u0008^\u0010_J\u000f\u0010`\u001a\u0004\u0018\u00010I\u00a2\u0006\u0004\u0008`\u0010aJ\u0013\u0010d\u001a\u0008\u0012\u0004\u0012\u00020c0b\u00a2\u0006\u0004\u0008d\u0010eJ\u001b\u0010g\u001a\u00020\u00142\u000c\u0010f\u001a\u0008\u0012\u0004\u0012\u00020c0b\u00a2\u0006\u0004\u0008g\u0010hJ\u0015\u0010k\u001a\u00020j2\u0006\u0010i\u001a\u00020?\u00a2\u0006\u0004\u0008k\u0010lJ\u001d\u0010m\u001a\u00020\u00142\u0006\u0010f\u001a\u00020j2\u0006\u0010i\u001a\u00020?\u00a2\u0006\u0004\u0008m\u0010nJ9\u0010u\u001a\u0004\u0018\u00010t2\u0006\u0010o\u001a\u00020\u00172\u000c\u0010p\u001a\u0008\u0012\u0004\u0012\u00020\u00170b2\u0006\u0010r\u001a\u00020q2\n\u0008\u0002\u0010s\u001a\u0004\u0018\u00010I\u00a2\u0006\u0004\u0008u\u0010vJ\u001d\u0010x\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u00172\u0006\u0010w\u001a\u00020t\u00a2\u0006\u0004\u0008x\u0010yJ+\u0010{\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0001\u0018\u00010]2\u0006\u0010z\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020\u0017\u00a2\u0006\u0004\u0008{\u0010|J1\u0010~\u001a\u00020\u00142\u0006\u0010z\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020\u00172\u0012\u0010}\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010]\u00a2\u0006\u0004\u0008~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0005\u0008\u0080\u0001\u0010$J\u0018\u0010\u0082\u0001\u001a\u00020\u00142\u0007\u0010\u0081\u0001\u001a\u00020\u0017\u00a2\u0006\u0005\u0008\u0082\u0001\u0010\'J\u001a\u0010\u0085\u0001\u001a\u00020\u00142\u0008\u0010\u0084\u0001\u001a\u00030\u0083\u0001\u00a2\u0006\u0006\u0008\u0085\u0001\u0010\u0086\u0001J\u0013\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001\u00a2\u0006\u0006\u0008\u0088\u0001\u0010\u0089\u0001J\u001a\u0010\u008b\u0001\u001a\u00020\u00142\u0008\u0010\u008a\u0001\u001a\u00030\u0087\u0001\u00a2\u0006\u0006\u0008\u008b\u0001\u0010\u008c\u0001J\u001a\u0010\u008d\u0001\u001a\u00020\u00142\u0008\u0010\u008a\u0001\u001a\u00030\u0087\u0001\u00a2\u0006\u0006\u0008\u008d\u0001\u0010\u008c\u0001J\u0013\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001\u00a2\u0006\u0006\u0008\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\u00142\u0008\u0010\u0091\u0001\u001a\u00030\u008e\u0001\u00a2\u0006\u0006\u0008\u0092\u0001\u0010\u0093\u0001J!\u0010\u0097\u0001\u001a\u00020\u00142\u000f\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u0094\u0001\u00a2\u0006\u0006\u0008\u0097\u0001\u0010\u0098\u0001J\u0013\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u0001\u00a2\u0006\u0006\u0008\u009a\u0001\u0010\u009b\u0001J\u001a\u0010\u009d\u0001\u001a\u00020\u00142\u0008\u0010\u009c\u0001\u001a\u00030\u0099\u0001\u00a2\u0006\u0006\u0008\u009d\u0001\u0010\u009e\u0001J\u0012\u0010\u009f\u0001\u001a\u0004\u0018\u00010 \u00a2\u0006\u0006\u0008\u009f\u0001\u0010\u00a0\u0001J\u001a\u0010\u00a3\u0001\u001a\u00020\u00142\u0008\u0010\u00a2\u0001\u001a\u00030\u00a1\u0001\u00a2\u0006\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001J\u0019\u0010\u00a6\u0001\u001a\u00020\u00142\u0007\u0010\u00a5\u0001\u001a\u00020 \u00a2\u0006\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001J\u001f\u0010\u00a9\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030\u00a8\u0001\u0018\u00010]\u00a2\u0006\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001J#\u0010\u00ad\u0001\u001a\u00020\u00142\u0007\u0010\u00ab\u0001\u001a\u00020\u00172\u0008\u0010\u00ac\u0001\u001a\u00030\u00a8\u0001\u00a2\u0006\u0006\u0008\u00ad\u0001\u0010\u00ae\u0001J\u0018\u0010\u00af\u0001\u001a\u00020\u00142\u0007\u0010\u00ab\u0001\u001a\u00020\u0017\u00a2\u0006\u0005\u0008\u00af\u0001\u0010\'J\u000f\u0010\u00b0\u0001\u001a\u00020I\u00a2\u0006\u0005\u0008\u00b0\u0001\u0010KJ\u000f\u0010\u00b1\u0001\u001a\u00020\u0014\u00a2\u0006\u0005\u0008\u00b1\u0001\u00104J\u000f\u0010\u00b2\u0001\u001a\u00020\u0014\u00a2\u0006\u0005\u0008\u00b2\u0001\u00104J\u000f\u0010\u00b3\u0001\u001a\u00020\u0014\u00a2\u0006\u0005\u0008\u00b3\u0001\u00104J\u000f\u0010\u00b4\u0001\u001a\u00020\u0014\u00a2\u0006\u0005\u0008\u00b4\u0001\u00104J\u001d\u0010\u00b7\u0001\u001a\u0004\u0018\u00010\u00172\u0007\u0010\u00ab\u0001\u001a\u00020\u0017H\u0000\u00a2\u0006\u0006\u0008\u00b5\u0001\u0010\u00b6\u0001J\'\u0010\u00bb\u0001\u001a\u00020\u00142\u0013\u0010\u00b8\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170]H\u0000\u00a2\u0006\u0006\u0008\u00b9\u0001\u0010\u00ba\u0001J\u0011\u0010\u00bc\u0001\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0005\u0008\u00bc\u0001\u0010$J\u000f\u0010\u00bd\u0001\u001a\u00020?\u00a2\u0006\u0005\u0008\u00bd\u0001\u0010AJ+\u0010\u00c0\u0001\u001a\u00020\u00142\u0007\u0010\u00ab\u0001\u001a\u00020\u00172\u0007\u0010\u00be\u0001\u001a\u00020I2\u0007\u0010\u00bf\u0001\u001a\u00020?\u00a2\u0006\u0006\u0008\u00c0\u0001\u0010\u00c1\u0001J$\u0010\u00c2\u0001\u001a\u0004\u0018\u00010I2\u0007\u0010\u00ab\u0001\u001a\u00020\u00172\u0007\u0010\u00bf\u0001\u001a\u00020?\u00a2\u0006\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001J\u001e\u0010\u00c4\u0001\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0006\u0008\u00c4\u0001\u0010\u00c5\u0001J\u0019\u0010\u00c6\u0001\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u0017H\u0002\u00a2\u0006\u0005\u0008\u00c6\u0001\u0010\'J\u001a\u0010\u00c8\u0001\u001a\u00020\u00142\u0007\u0010\u00c7\u0001\u001a\u00020\u0017H\u0002\u00a2\u0006\u0005\u0008\u00c8\u0001\u0010\'J\u001c\u0010\u00ca\u0001\u001a\u00020\u00142\t\u0010\u00c9\u0001\u001a\u0004\u0018\u00010\u0017H\u0002\u00a2\u0006\u0005\u0008\u00ca\u0001\u0010\'J\u001a\u0010\u00cc\u0001\u001a\u00020\u00142\u0007\u0010\u00cb\u0001\u001a\u00020\u0017H\u0002\u00a2\u0006\u0005\u0008\u00cc\u0001\u0010\'J\u0015\u0010\u00ce\u0001\u001a\u0005\u0018\u00010\u00cd\u0001H\u0002\u00a2\u0006\u0006\u0008\u00ce\u0001\u0010\u00cf\u0001J\u001a\u0010\u00d0\u0001\u001a\u00020\u00172\u0006\u0010i\u001a\u00020?H\u0002\u00a2\u0006\u0006\u0008\u00d0\u0001\u0010\u00d1\u0001J$\u0010\u00d4\u0001\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u00172\u0008\u0010\u00d3\u0001\u001a\u00030\u00d2\u0001H\u0002\u00a2\u0006\u0006\u0008\u00d4\u0001\u0010\u00d5\u0001J$\u0010\u00d8\u0001\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u00172\u0008\u0010\u00d7\u0001\u001a\u00030\u00d6\u0001H\u0002\u00a2\u0006\u0006\u0008\u00d8\u0001\u0010\u00d9\u0001J\u001a\u0010\u00da\u0001\u001a\u00020\u00172\u0006\u0010o\u001a\u00020\u0017H\u0002\u00a2\u0006\u0006\u0008\u00da\u0001\u0010\u00b6\u0001J\u001a\u0010\u00db\u0001\u001a\u00020\u00172\u0006\u0010o\u001a\u00020\u0017H\u0002\u00a2\u0006\u0006\u0008\u00db\u0001\u0010\u00b6\u0001J\u001a\u0010\u00dc\u0001\u001a\u00020\u00172\u0006\u0010z\u001a\u00020\u0017H\u0002\u00a2\u0006\u0006\u0008\u00dc\u0001\u0010\u00b6\u0001J#\u0010\u00de\u0001\u001a\u00020\u00172\u0006\u0010o\u001a\u00020\u00172\u0007\u0010\u00dd\u0001\u001a\u00020\u0017H\u0002\u00a2\u0006\u0006\u0008\u00de\u0001\u0010\u00df\u0001J\u0015\u0010\u00e0\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0002\u00a2\u0006\u0006\u0008\u00e0\u0001\u0010\u0089\u0001J\u0015\u0010\u00e1\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0002\u00a2\u0006\u0006\u0008\u00e1\u0001\u0010\u0090\u0001J!\u0010\u00e2\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030\u00a8\u0001\u0018\u00010]H\u0002\u00a2\u0006\u0006\u0008\u00e2\u0001\u0010\u00aa\u0001J0\u0010\u00e5\u0001\u001a\u00020\u00142\r\u0010\u00e3\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00170b2\r\u0010\u00e4\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00170bH\u0002\u00a2\u0006\u0006\u0008\u00e5\u0001\u0010\u00e6\u0001J;\u0010\u00ea\u0001\u001a\u0004\u0018\u00018\u0000\"\u0007\u0008\u0000\u0010\u00e7\u0001\u0018\u00012\u0007\u0010\u00ab\u0001\u001a\u00020\u00172\u0012\u0008\u0002\u0010\u00e9\u0001\u001a\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00e8\u0001H\u0082\u0008\u00a2\u0006\u0006\u0008\u00ea\u0001\u0010\u00eb\u0001J%\u0010\u00ec\u0001\u001a\u00020\u00142\u0007\u0010\u00ab\u0001\u001a\u00020\u00172\u0008\u0010f\u001a\u0004\u0018\u00010\u0001H\u0002\u00a2\u0006\u0006\u0008\u00ec\u0001\u0010\u00ed\u0001JM\u0010\u00f3\u0001\u001a\u0004\u0018\u00018\u0001\"\u0005\u0008\u0000\u0010\u00ee\u0001\"\u0005\u0008\u0001\u0010\u00ef\u0001*\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00f0\u00012\u0007\u0010\u00ab\u0001\u001a\u00028\u00002\u000e\u0010\u00f2\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u00f1\u0001H\u0082\u0008\u00a2\u0006\u0006\u0008\u00f3\u0001\u0010\u00f4\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0003\u0010\u00f5\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0005\u0010\u00f6\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0007\u0010\u00f7\u0001R\u0015\u0010\u0008\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0008\u0010\u00f7\u0001R\u0015\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\t\u0010\u00f7\u0001R\u001d\u0010\u00f8\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00f8\u0001\u0010\u00f9\u0001R#\u0010\u00fa\u0001\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020 0\u001f0\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00fa\u0001\u0010\u00f9\u0001R$\u0010\u00fc\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00fb\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00fc\u0001\u0010\u00fd\u0001R\u0017\u0010\u00fe\u0001\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00fe\u0001\u0010\u00f7\u0001R*\u0010\u0080\u0002\u001a\u00030\u00ff\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0080\u0002\u0010\u0081\u0002\u001a\u0006\u0008\u0082\u0002\u0010\u0083\u0002\"\u0006\u0008\u0084\u0002\u0010\u0085\u0002\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0087\u0002"
    }
    d2 = {
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "",
        "Lcom/adapty/internal/data/cache/PreferenceManager;",
        "preferenceManager",
        "Lcom/adapty/internal/utils/FallbackPaywallRetriever;",
        "fallbackPaywallRetriever",
        "Ljava/util/concurrent/locks/ReentrantReadWriteLock;",
        "crossPlacementInfoLock",
        "productPALMappingLock",
        "validateDataLock",
        "Lcom/adapty/models/AdaptyConfig$ServerCluster;",
        "serverCluster",
        "<init>",
        "(Lcom/adapty/internal/data/cache/PreferenceManager;Lcom/adapty/internal/utils/FallbackPaywallRetriever;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Lcom/adapty/models/AdaptyConfig$ServerCluster;)V",
        "Lcom/adapty/internal/data/models/ProfileDto;",
        "profile",
        "Lcom/adapty/internal/data/models/InstallationMeta;",
        "installationMeta",
        "Lcom/adapty/internal/utils/ProfileStateChange;",
        "profileStateChange",
        "LTi2;",
        "updateDataOnCreateProfile",
        "(Lcom/adapty/internal/data/models/ProfileDto;Lcom/adapty/internal/data/models/InstallationMeta;Lcom/adapty/internal/utils/ProfileStateChange;LyF;)Ljava/lang/Object;",
        "",
        "profileIdWhenRequestSent",
        "updateOnProfileReceived",
        "(Lcom/adapty/internal/data/models/ProfileDto;Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "LS31;",
        "subscribeOnProfileChanges",
        "()LS31;",
        "Ly90;",
        "Lcom/adapty/utils/AdaptyResult;",
        "Lcom/adapty/internal/data/models/InstallRegistrationResponseData;",
        "subscribeOnInstallRegistration",
        "()Ly90;",
        "getAppKey",
        "()Ljava/lang/String;",
        "appKey",
        "saveAppKey",
        "(Ljava/lang/String;)V",
        "getProfileId",
        "getCustomerUserId",
        "Lcom/adapty/internal/domain/models/IdentityParams;",
        "getIdentityParams",
        "()Lcom/adapty/internal/domain/models/IdentityParams;",
        "Lkotlin/Pair;",
        "getUnsyncedAuthData",
        "()Lkotlin/Pair;",
        "newIdentityParams",
        "prepareIdentityParamsToSync",
        "(Lcom/adapty/internal/domain/models/IdentityParams;)V",
        "prepareProfileIdToSync",
        "()V",
        "getInstallationMetaId",
        "getInstallationMeta",
        "()Lcom/adapty/internal/data/models/InstallationMeta;",
        "saveLastSentInstallationMeta",
        "(Lcom/adapty/internal/data/models/InstallationMeta;)V",
        "getLastSentIp",
        "ip",
        "profileId",
        "saveLastSentIp",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "",
        "getPurchasesHaveBeenSynced",
        "()Z",
        "synced",
        "setPurchasesHaveBeenSynced",
        "(Z)V",
        "getExternalAnalyticsEnabled",
        "()Ljava/lang/Boolean;",
        "enabled",
        "saveExternalAnalyticsEnabled",
        "",
        "getLastAppOpenedTime",
        "()J",
        "timeMillis",
        "saveLastAppOpenedTime",
        "(J)V",
        "getLastWebPaywallOpenedTime",
        "saveLastWebPaywallOpenedTime",
        "getLastWebPaywallProfileRefreshStartTime",
        "saveLastWebPaywallProfileRefreshStartTime",
        "getLastRequestedCrossPlacementInfoTime",
        "saveLastRequestedCrossPlacementInfoTime",
        "clearLastRequestedCrossPlacementInfoTime",
        "getProfile",
        "()Lcom/adapty/internal/data/models/ProfileDto;",
        "placementId",
        "Lcom/adapty/internal/data/models/FallbackVariations;",
        "getPaywallVariationsFallback",
        "(Ljava/lang/String;)Lcom/adapty/internal/data/models/FallbackVariations;",
        "viewConfigurationId",
        "",
        "getFlowViewConfigFallback",
        "(Ljava/lang/String;)Ljava/util/Map;",
        "getFallbackPaywallsSnapshotAt",
        "()Ljava/lang/Long;",
        "",
        "Lcom/adapty/internal/data/models/SyncedPurchase;",
        "getSyncedPurchases",
        "()Ljava/util/Set;",
        "data",
        "saveSyncedPurchases",
        "(Ljava/util/Set;)V",
        "isSystemLog",
        "Lcom/adapty/internal/data/models/AnalyticsData;",
        "getAnalyticsData",
        "(Z)Lcom/adapty/internal/data/models/AnalyticsData;",
        "saveAnalyticsData",
        "(Lcom/adapty/internal/data/models/AnalyticsData;Z)V",
        "id",
        "locales",
        "Lcom/adapty/internal/domain/VariationType;",
        "variationType",
        "maxAgeMillis",
        "Lcom/adapty/internal/data/models/Variation;",
        "getVariation",
        "(Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;",
        "variation",
        "saveVariation",
        "(Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V",
        "flowId",
        "getFlowViewConfig",
        "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;",
        "config",
        "saveFlowViewConfig",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V",
        "getOnboardingVariationId",
        "onboardingVariationId",
        "saveOnboardingVariationId",
        "Lcom/adapty/utils/FileLocation;",
        "source",
        "saveFallback",
        "(Lcom/adapty/utils/FileLocation;)V",
        "Lcom/adapty/internal/data/models/CrossPlacementInfo;",
        "getCrossPlacementInfo",
        "()Lcom/adapty/internal/data/models/CrossPlacementInfo;",
        "crossPlacementInfo",
        "saveCrossPlacementInfo",
        "(Lcom/adapty/internal/data/models/CrossPlacementInfo;)V",
        "saveCrossPlacementInfoFromPaywall",
        "Lcom/adapty/internal/data/models/ProductPALMappings;",
        "getProductPALMappings",
        "()Lcom/adapty/internal/data/models/ProductPALMappings;",
        "productPALMappings",
        "saveProductPALMappings",
        "(Lcom/adapty/internal/data/models/ProductPALMappings;)V",
        "",
        "Lcom/adapty/internal/data/models/ProductDto;",
        "products",
        "saveProductPALMappingsFromPaywall",
        "(Ljava/util/Collection;)V",
        "Lcom/adapty/internal/data/models/InstallData;",
        "getInstallData",
        "()Lcom/adapty/internal/data/models/InstallData;",
        "installData",
        "saveInstallData",
        "(Lcom/adapty/internal/data/models/InstallData;)V",
        "getInstallRegistrationResponseData",
        "()Lcom/adapty/internal/data/models/InstallRegistrationResponseData;",
        "Lcom/adapty/errors/AdaptyError;",
        "error",
        "saveInstallRegistrationResponseError",
        "(Lcom/adapty/errors/AdaptyError;)V",
        "installRegistrationResponseData",
        "saveInstallRegistrationResponseData",
        "(Lcom/adapty/internal/data/models/InstallRegistrationResponseData;)V",
        "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;",
        "getUnsyncedValidateData",
        "()Ljava/util/Map;",
        "key",
        "validateData",
        "saveUnsyncedValidateData",
        "(Ljava/lang/String;Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;)V",
        "removeUnsyncedValidateData",
        "getSessionCount",
        "incrementSessionCount",
        "clearOnLogout",
        "clearSyncedPurchases",
        "clearOnAppKeyChanged",
        "getString$adapty_release",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "getString",
        "map",
        "saveRequestOrResponseLatestData$adapty_release",
        "(Ljava/util/Map;)V",
        "saveRequestOrResponseLatestData",
        "getSessionId",
        "hasLocalProfile",
        "value",
        "isPersisted",
        "setLongValue",
        "(Ljava/lang/String;JZ)V",
        "getLongValue",
        "(Ljava/lang/String;Z)Ljava/lang/Long;",
        "saveProfile",
        "(Lcom/adapty/internal/data/models/ProfileDto;LyF;)Ljava/lang/Object;",
        "saveProfileId",
        "newProfileId",
        "onNewProfileIdReceived",
        "customerUserId",
        "saveCustomerUserId",
        "installationMetaId",
        "saveInstallationMetaId",
        "Lcom/adapty/internal/data/models/FallbackPaywallsInfo;",
        "getFallbackPaywallsMetaInfo",
        "()Lcom/adapty/internal/data/models/FallbackPaywallsInfo;",
        "getAnalyticsKey",
        "(Z)Ljava/lang/String;",
        "Lcom/adapty/internal/data/models/Onboarding;",
        "onboarding",
        "saveOnboarding",
        "(Ljava/lang/String;Lcom/adapty/internal/data/models/Onboarding;)V",
        "Lcom/adapty/internal/data/models/FlowDto;",
        "flow",
        "saveFlow",
        "(Ljava/lang/String;Lcom/adapty/internal/data/models/FlowDto;)V",
        "getOnboardingCacheKey",
        "getFlowCacheKey",
        "getFlowViewConfigCacheKey",
        "startPart",
        "getVariationCacheKey",
        "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
        "getCrossPlacementInfoInternal",
        "getProductPALMappingsInternal",
        "getUnsyncedValidateDataInternal",
        "containsKeys",
        "startsWithKeys",
        "clearData",
        "(Ljava/util/Set;Ljava/util/Set;)V",
        "T",
        "Ljava/lang/Class;",
        "classOfT",
        "getData",
        "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;",
        "saveData",
        "(Ljava/lang/String;Ljava/lang/Object;)V",
        "K",
        "V",
        "Ljava/util/concurrent/ConcurrentMap;",
        "Lkotlin/Function0;",
        "defaultValue",
        "safeGetOrPut",
        "(Ljava/util/concurrent/ConcurrentMap;Ljava/lang/Object;Lte0;)Ljava/lang/Object;",
        "Lcom/adapty/internal/data/cache/PreferenceManager;",
        "Lcom/adapty/internal/utils/FallbackPaywallRetriever;",
        "Ljava/util/concurrent/locks/ReentrantReadWriteLock;",
        "currentProfile",
        "LS31;",
        "installRegistration",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "cache",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "installationMetaLock",
        "Lcom/adapty/internal/data/models/NetConfig;",
        "netConfig",
        "Lcom/adapty/internal/data/models/NetConfig;",
        "getNetConfig",
        "()Lcom/adapty/internal/data/models/NetConfig;",
        "setNetConfig",
        "(Lcom/adapty/internal/data/models/NetConfig;)V",
        "Companion",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final CURRENT_CACHED_FLOW_BUILDER_VERSION:I = 0x1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final CURRENT_CACHED_FLOW_VERSION:I = 0x1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final CURRENT_CACHED_ONBOARDING_VERSION:I = 0x1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final CURRENT_CACHED_PRODUCT_PAL_MAPPING_VERSION:I = 0x2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final Companion:Lcom/adapty/internal/data/cache/CacheRepository$Companion;


# instance fields
.field private final cache:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field private final currentProfile:LS31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS31;"
        }
    .end annotation
.end field

.field private final fallbackPaywallRetriever:Lcom/adapty/internal/utils/FallbackPaywallRetriever;

.field private final installRegistration:LS31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS31;"
        }
    .end annotation
.end field

.field private final installationMetaLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field private volatile netConfig:Lcom/adapty/internal/data/models/NetConfig;

.field private final preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

.field private final productPALMappingLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field private final validateDataLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/data/cache/CacheRepository$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/data/cache/CacheRepository$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/data/cache/CacheRepository;->Companion:Lcom/adapty/internal/data/cache/CacheRepository$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/internal/data/cache/PreferenceManager;Lcom/adapty/internal/utils/FallbackPaywallRetriever;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Lcom/adapty/models/AdaptyConfig$ServerCluster;)V
    .locals 1

    const-string v0, "preferenceManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fallbackPaywallRetriever"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "crossPlacementInfoLock"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "productPALMappingLock"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "validateDataLock"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serverCluster"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    iput-object p2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->fallbackPaywallRetriever:Lcom/adapty/internal/utils/FallbackPaywallRetriever;

    iput-object p3, p0, Lcom/adapty/internal/data/cache/CacheRepository;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    iput-object p4, p0, Lcom/adapty/internal/data/cache/CacheRepository;->productPALMappingLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    iput-object p5, p0, Lcom/adapty/internal/data/cache/CacheRepository;->validateDataLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    const/4 p1, 0x0

    const/4 p2, 0x0

    const/4 p3, 0x7

    invoke-static {p1, p1, p2, p3}, LU51;->d(IILcr;I)LpT1;

    move-result-object p4

    iput-object p4, p0, Lcom/adapty/internal/data/cache/CacheRepository;->currentProfile:LS31;

    invoke-static {p1, p1, p2, p3}, LU51;->d(IILcr;I)LpT1;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->installRegistration:LS31;

    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    const/16 p2, 0x20

    invoke-direct {p1, p2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    iput-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance p1, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->installationMetaLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    sget-object p1, Lcom/adapty/internal/data/models/NetConfig;->Companion:Lcom/adapty/internal/data/models/NetConfig$Companion;

    invoke-virtual {p1, p6}, Lcom/adapty/internal/data/models/NetConfig$Companion;->createDefault(Lcom/adapty/models/AdaptyConfig$ServerCluster;)Lcom/adapty/internal/data/models/NetConfig;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->netConfig:Lcom/adapty/internal/data/models/NetConfig;

    return-void
.end method

.method public static final synthetic access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    return-object p0
.end method

.method public static final synthetic access$getCurrentProfile$p(Lcom/adapty/internal/data/cache/CacheRepository;)LS31;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->currentProfile:LS31;

    return-object p0
.end method

.method public static final synthetic access$getInstallRegistration$p(Lcom/adapty/internal/data/cache/CacheRepository;)LS31;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->installRegistration:LS31;

    return-object p0
.end method

.method public static final synthetic access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    return-object p0
.end method

.method public static final synthetic access$saveProfile(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/models/ProfileDto;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveProfile(Lcom/adapty/internal/data/models/ProfileDto;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final clearData(Ljava/util/Set;Ljava/util/Set;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/data/cache/PreferenceManager;->getKeysToRemove(Ljava/util/Set;Ljava/util/Set;)Ljava/util/Set;

    move-result-object p1

    iget-object p2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    move-object v0, p1

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p2, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {p2, p1}, Lcom/adapty/internal/data/cache/PreferenceManager;->clearData(Ljava/util/Set;)V

    return-void
.end method

.method private final getAnalyticsKey(Z)Ljava/lang/String;
    .locals 0

    if-eqz p1, :cond_0

    const-string p1, "LOW_PRIORITY_EVENTS"

    return-object p1

    :cond_0
    const-string p1, "KINESIS_RECORDS"

    return-object p1
.end method

.method private final getCrossPlacementInfoInternal()Lcom/adapty/internal/data/models/CrossPlacementInfo;
    .locals 6

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    const-string v1, "CROSS_PLACEMENT_INFO"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_4

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v4

    invoke-interface {v4, v1, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-static {v2, v4}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_0

    :cond_0
    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_1

    :try_start_0
    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v2

    new-instance v5, Lcom/adapty/internal/data/cache/CacheRepository$getCrossPlacementInfoInternal$$inlined$getData$default$1;

    invoke-direct {v5}, Lcom/adapty/internal/data/cache/CacheRepository$getCrossPlacementInfoInternal$$inlined$getData$default$1;-><init>()V

    invoke-virtual {v5}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_1
    move-object v2, v3

    :goto_1
    if-eqz v2, :cond_3

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    move-object v2, v0

    goto :goto_2

    :cond_3
    move-object v2, v3

    :cond_4
    :goto_2
    instance-of v0, v2, Lcom/adapty/internal/data/cache/CacheEntity;

    if-nez v0, :cond_5

    move-object v2, v3

    :cond_5
    check-cast v2, Lcom/adapty/internal/data/cache/CacheEntity;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheEntity;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lcom/adapty/internal/data/models/CrossPlacementInfo;

    :cond_6
    return-object v3
.end method

.method private final getData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_3

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-interface {v3, p1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-static {v1, v3}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    move-object v3, v2

    :goto_0
    if-eqz v3, :cond_2

    if-eqz p2, :cond_1

    :try_start_0
    invoke-static {v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v4

    invoke-virtual {v4, v3, p2}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    invoke-static {}, Lbz0;->c0()V

    throw v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_2
    move-object p2, v2

    :goto_1
    if-eqz p2, :cond_3

    invoke-interface {v0, p1, p2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    invoke-static {}, Lbz0;->c0()V

    throw v2
.end method

.method public static getData$default(Lcom/adapty/internal/data/cache/CacheRepository;Ljava/lang/String;Ljava/lang/Class;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 2

    and-int/lit8 p3, p3, 0x2

    const/4 p4, 0x0

    if-eqz p3, :cond_0

    move-object p2, p4

    :cond_0
    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object p3

    invoke-interface {p3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_4

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object p0

    invoke-static {p0}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0, p1, p4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {p0, v0}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    move-object v0, p4

    :goto_0
    if-eqz v0, :cond_3

    if-eqz p2, :cond_2

    :try_start_0
    invoke-static {p0}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v1

    invoke-virtual {v1, v0, p2}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {p0}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    invoke-static {}, Lbz0;->c0()V

    throw p4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_3
    move-object p2, p4

    :goto_1
    if-eqz p2, :cond_4

    invoke-interface {p3, p1, p2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    invoke-static {}, Lbz0;->c0()V

    throw p4
.end method

.method private final getFallbackPaywallsMetaInfo()Lcom/adapty/internal/data/models/FallbackPaywallsInfo;
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "FALLBACK_FILE"

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lcom/adapty/internal/data/models/FallbackPaywallsInfo;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/adapty/internal/data/models/FallbackPaywallsInfo;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private final getFlowCacheKey(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "get_flow_"

    invoke-direct {p0, p1, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getVariationCacheKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final getFlowViewConfigCacheKey(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const-string v0, "get_flow_builder_"

    const-string v1, "_response"

    invoke-static {v0, p1, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final getOnboardingCacheKey(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "get_onboarding_"

    invoke-direct {p0, p1, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getVariationCacheKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final getProductPALMappingsInternal()Lcom/adapty/internal/data/models/ProductPALMappings;
    .locals 6

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    const-string v1, "PRODUCT_PAL_MAPPINGS"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_4

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v4

    invoke-interface {v4, v1, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-static {v2, v4}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_0

    :cond_0
    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_1

    :try_start_0
    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v2

    new-instance v5, Lcom/adapty/internal/data/cache/CacheRepository$getProductPALMappingsInternal$$inlined$getData$default$1;

    invoke-direct {v5}, Lcom/adapty/internal/data/cache/CacheRepository$getProductPALMappingsInternal$$inlined$getData$default$1;-><init>()V

    invoke-virtual {v5}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_1
    move-object v2, v3

    :goto_1
    if-eqz v2, :cond_3

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    move-object v2, v0

    goto :goto_2

    :cond_3
    move-object v2, v3

    :cond_4
    :goto_2
    instance-of v0, v2, Lcom/adapty/internal/data/cache/CacheEntity;

    if-nez v0, :cond_5

    move-object v2, v3

    :cond_5
    check-cast v2, Lcom/adapty/internal/data/cache/CacheEntity;

    if-eqz v2, :cond_7

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheEntity;->getVersion()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_6

    goto :goto_3

    :cond_6
    move-object v2, v3

    :goto_3
    if-eqz v2, :cond_7

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheEntity;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lcom/adapty/internal/data/models/ProductPALMappings;

    :cond_7
    return-object v3
.end method

.method private final getUnsyncedValidateDataInternal()Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;",
            ">;"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    const-string v1, "UNSYNCED_VALIDATE_DATA"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_4

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v4

    invoke-interface {v4, v1, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-static {v2, v4}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_0

    :cond_0
    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_1

    :try_start_0
    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v2

    new-instance v5, Lcom/adapty/internal/data/cache/CacheRepository$getUnsyncedValidateDataInternal$$inlined$getData$default$1;

    invoke-direct {v5}, Lcom/adapty/internal/data/cache/CacheRepository$getUnsyncedValidateDataInternal$$inlined$getData$default$1;-><init>()V

    invoke-virtual {v5}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_1
    move-object v2, v3

    :goto_1
    if-eqz v2, :cond_3

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    move-object v2, v0

    goto :goto_2

    :cond_3
    move-object v2, v3

    :cond_4
    :goto_2
    instance-of v0, v2, Lcom/adapty/internal/data/cache/CacheEntity;

    if-nez v0, :cond_5

    move-object v2, v3

    :cond_5
    check-cast v2, Lcom/adapty/internal/data/cache/CacheEntity;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheEntity;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ljava/util/Map;

    :cond_6
    return-object v3
.end method

.method public static synthetic getVariation$default(Lcom/adapty/internal/data/cache/CacheRepository;Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;ILjava/lang/Object;)Lcom/adapty/internal/data/models/Variation;
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/internal/data/cache/CacheRepository;->getVariation(Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p0

    return-object p0
.end method

.method private final getVariationCacheKey(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "_response"

    invoke-static {p2, p1, v0}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final onNewProfileIdReceived(Ljava/lang/String;)V
    .locals 8

    const-string v6, "get_purchaser_info_response"

    const-string v7, "get_purchaser_info_response_hash"

    const-string v0, "PROFILE"

    const-string v1, "SYNCED_PURCHASES"

    const-string v2, "PURCHASES_HAVE_BEEN_SYNCED"

    const-string v3, "APP_OPENED_TIME"

    const-string v4, "get_products_response"

    const-string v5, "get_products_response_hash"

    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    const-string v1, "get_onboarding_"

    const-string v2, "get_flow_"

    const-string v3, "get_paywall_"

    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Lcom/adapty/internal/data/cache/CacheRepository;->clearData(Ljava/util/Set;Ljava/util/Set;)V

    invoke-direct {p0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->saveProfileId(Ljava/lang/String;)V

    return-void
.end method

.method private final safeGetOrPut(Ljava/util/concurrent/ConcurrentMap;Ljava/lang/Object;Lte0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/ConcurrentMap<",
            "TK;TV;>;TK;",
            "Lte0;",
            ")TV;"
        }
    .end annotation

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-interface {p3}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p3

    if-eqz p3, :cond_1

    invoke-interface {p1, p2, p3}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    return-object p3

    :cond_0
    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1

    :cond_2
    return-object v0
.end method

.method private final saveCustomerUserId(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "UNSYNCED_IDENTITY_PARAMS"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lcom/adapty/internal/domain/models/IdentityParams;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v0, v2

    :cond_0
    check-cast v0, Lcom/adapty/internal/domain/models/IdentityParams;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/adapty/internal/domain/models/IdentityParams;->getObfuscatedAccountId()Ljava/lang/String;

    move-result-object v2

    :cond_1
    sget-object v0, Lcom/adapty/internal/domain/models/IdentityParams;->Companion:Lcom/adapty/internal/domain/models/IdentityParams$Companion;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/domain/models/IdentityParams$Companion;->from(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/domain/models/IdentityParams;

    move-result-object v0

    const-string v1, "IDENTITY_PARAMS"

    if-eqz v0, :cond_2

    iget-object v3, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    const-string v0, "CUSTOMER_USER_ID"

    if-eqz p1, :cond_3

    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v1, v0, p1}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveString(Ljava/lang/String;Ljava/lang/String;)Z

    goto :goto_1

    :cond_3
    iget-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-static {v0}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/adapty/internal/data/cache/PreferenceManager;->clearData(Ljava/util/Set;)V

    :goto_1
    const-string p1, "GP_OBFUSCATED_ACCOUNT_ID"

    if-eqz v2, :cond_4

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v0, p1, v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveString(Ljava/lang/String;Ljava/lang/String;)Z

    return-void

    :cond_4
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-static {p1}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/adapty/internal/data/cache/PreferenceManager;->clearData(Ljava/util/Set;)V

    return-void
.end method

.method private final saveData(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    if-eqz p2, :cond_0

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveData(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private final saveFlow(Ljava/lang/String;Lcom/adapty/internal/data/models/FlowDto;)V
    .locals 7

    invoke-direct {p0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getFlowCacheKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Lcom/adapty/internal/data/cache/CacheEntity;

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v2, 0x1

    const-wide/16 v3, 0x0

    move-object v1, p2

    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/data/cache/CacheEntity;-><init>(Ljava/lang/Object;IJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, p1, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private final saveInstallationMetaId(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "INSTALLATION_META_ID"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v0, v1, p1}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveString(Ljava/lang/String;Ljava/lang/String;)Z

    return-void
.end method

.method public static synthetic saveLastSentIp$default(Lcom/adapty/internal/data/cache/CacheRepository;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveLastSentIp(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private final saveOnboarding(Ljava/lang/String;Lcom/adapty/internal/data/models/Onboarding;)V
    .locals 7

    invoke-direct {p0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getOnboardingCacheKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Lcom/adapty/internal/data/cache/CacheEntity;

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v2, 0x1

    const-wide/16 v3, 0x0

    move-object v1, p2

    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/data/cache/CacheEntity;-><init>(Ljava/lang/Object;IJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, p1, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private final saveProfile(Lcom/adapty/internal/data/models/ProfileDto;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/models/ProfileDto;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance p2, Lcom/adapty/internal/data/cache/CacheRepository$saveProfile$2$1;

    const/4 v0, 0x0

    invoke-direct {p2, p0, p1, v0}, Lcom/adapty/internal/data/cache/CacheRepository$saveProfile$2$1;-><init>(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/models/ProfileDto;LyF;)V

    invoke-static {p2}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    const-string p2, "PROFILE"

    invoke-direct {p0, p2, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p1
.end method

.method private final saveProfileId(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "PROFILE_ID"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v0, v1, p1}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveString(Ljava/lang/String;Ljava/lang/String;)Z

    return-void
.end method


# virtual methods
.method public final clearLastRequestedCrossPlacementInfoTime()V
    .locals 2

    const-string v0, "CROSSPLACEMENT_INFO_REQUESTED_TIME"

    invoke-static {v0}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sget-object v1, Ly00;->a:Ly00;

    invoke-direct {p0, v0, v1}, Lcom/adapty/internal/data/cache/CacheRepository;->clearData(Ljava/util/Set;Ljava/util/Set;)V

    return-void
.end method

.method public final clearOnAppKeyChanged()V
    .locals 20

    const-string v18, "YET_UNPROCESSED_VALIDATE_PRODUCT_INFO"

    const-string v19, "EXTERNAL_ANALYTICS_ENABLED"

    const-string v1, "CUSTOMER_USER_ID"

    const-string v2, "GP_OBFUSCATED_ACCOUNT_ID"

    const-string v3, "IDENTITY_PARAMS"

    const-string v4, "PROFILE_ID"

    const-string v5, "PROFILE"

    const-string v6, "SYNCED_PURCHASES"

    const-string v7, "PURCHASES_HAVE_BEEN_SYNCED"

    const-string v8, "APP_OPENED_TIME"

    const-string v9, "CROSSPLACEMENT_INFO_REQUESTED_TIME"

    const-string v10, "get_products_response"

    const-string v11, "get_products_response_hash"

    const-string v12, "get_products_response"

    const-string v13, "get_products_response_hash"

    const-string v14, "get_purchaser_info_response"

    const-string v15, "get_purchaser_info_response_hash"

    const-string v16, "CROSS_PLACEMENT_INFO"

    const-string v17, "KINESIS_RECORDS"

    filled-new-array/range {v1 .. v19}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    const-string v1, "get_onboarding_"

    const-string v2, "get_flow_"

    const-string v3, "get_paywall_"

    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    move-object/from16 v2, p0

    invoke-direct {v2, v0, v1}, Lcom/adapty/internal/data/cache/CacheRepository;->clearData(Ljava/util/Set;Ljava/util/Set;)V

    return-void
.end method

.method public final clearOnLogout()V
    .locals 14

    const-string v12, "get_purchaser_info_response_hash"

    const-string v13, "CROSS_PLACEMENT_INFO"

    const-string v0, "CUSTOMER_USER_ID"

    const-string v1, "GP_OBFUSCATED_ACCOUNT_ID"

    const-string v2, "IDENTITY_PARAMS"

    const-string v3, "PROFILE_ID"

    const-string v4, "PROFILE"

    const-string v5, "SYNCED_PURCHASES"

    const-string v6, "PURCHASES_HAVE_BEEN_SYNCED"

    const-string v7, "APP_OPENED_TIME"

    const-string v8, "CROSSPLACEMENT_INFO_REQUESTED_TIME"

    const-string v9, "get_products_response"

    const-string v10, "get_products_response_hash"

    const-string v11, "get_purchaser_info_response"

    filled-new-array/range {v0 .. v13}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    const-string v1, "get_onboarding_"

    const-string v2, "get_flow_"

    const-string v3, "get_paywall_"

    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Lcom/adapty/internal/data/cache/CacheRepository;->clearData(Ljava/util/Set;Ljava/util/Set;)V

    return-void
.end method

.method public final clearSyncedPurchases()V
    .locals 2

    const-string v0, "SYNCED_PURCHASES"

    const-string v1, "PURCHASES_HAVE_BEEN_SYNCED"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sget-object v1, Ly00;->a:Ly00;

    invoke-direct {p0, v0, v1}, Lcom/adapty/internal/data/cache/CacheRepository;->clearData(Ljava/util/Set;Ljava/util/Set;)V

    return-void
.end method

.method public final getAnalyticsData(Z)Lcom/adapty/internal/data/models/AnalyticsData;
    .locals 5

    invoke-direct {p0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getAnalyticsKey(Z)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_4

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-interface {v3, p1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-static {v1, v3}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    move-object v3, v2

    :goto_0
    if-eqz v3, :cond_1

    :try_start_0
    invoke-static {v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v1

    new-instance v4, Lcom/adapty/internal/data/cache/CacheRepository$getAnalyticsData$$inlined$getData$default$1;

    invoke-direct {v4}, Lcom/adapty/internal/data/cache/CacheRepository$getAnalyticsData$$inlined$getData$default$1;-><init>()V

    invoke-virtual {v4}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_1
    move-object v1, v2

    :goto_1
    if-eqz v1, :cond_3

    invoke-interface {v0, p1, v1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    move-object v1, p1

    goto :goto_2

    :cond_3
    move-object v1, v2

    :cond_4
    :goto_2
    instance-of p1, v1, Lcom/adapty/internal/data/models/AnalyticsData;

    if-nez p1, :cond_5

    goto :goto_3

    :cond_5
    move-object v2, v1

    :goto_3
    check-cast v2, Lcom/adapty/internal/data/models/AnalyticsData;

    if-nez v2, :cond_6

    sget-object p1, Lcom/adapty/internal/data/models/AnalyticsData;->Companion:Lcom/adapty/internal/data/models/AnalyticsData$Companion;

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/AnalyticsData$Companion;->getDEFAULT()Lcom/adapty/internal/data/models/AnalyticsData;

    move-result-object v2

    :cond_6
    return-object v2
.end method

.method public final getAppKey()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    const-string v1, "APP_KEY"

    invoke-virtual {v0, v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getCrossPlacementInfo()Lcom/adapty/internal/data/models/CrossPlacementInfo;
    .locals 3

    const-string v0, "crossPlacementInfoLock.readLock()"

    :try_start_0
    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    invoke-direct {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getCrossPlacementInfoInternal()Lcom/adapty/internal/data/models/CrossPlacementInfo;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v2

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-object v1

    :catchall_0
    move-exception v1

    iget-object v2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v2

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw v1
.end method

.method public final getCustomerUserId()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getIdentityParams()Lcom/adapty/internal/domain/models/IdentityParams;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/internal/domain/models/IdentityParams;->getCustomerUserId()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getExternalAnalyticsEnabled()Ljava/lang/Boolean;
    .locals 4

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "EXTERNAL_ANALYTICS_ENABLED"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_2

    iget-object v2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v2, v1, v3}, Lcom/adapty/internal/data/cache/PreferenceManager;->getBoolean(Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    goto :goto_0

    :cond_1
    move-object v2, v3

    :cond_2
    :goto_0
    instance-of v0, v2, Ljava/lang/Boolean;

    if-eqz v0, :cond_3

    check-cast v2, Ljava/lang/Boolean;

    return-object v2

    :cond_3
    return-object v3
.end method

.method public final getFallbackPaywallsSnapshotAt()Ljava/lang/Long;
    .locals 2

    invoke-direct {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getFallbackPaywallsMetaInfo()Lcom/adapty/internal/data/models/FallbackPaywallsInfo;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/FallbackPaywallsInfo;->getMeta()Lcom/adapty/internal/data/models/FallbackPaywallsInfo$Meta;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/FallbackPaywallsInfo$Meta;->getSnapshotAt()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getFlowViewConfig(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    const-string v0, "flowId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewConfigurationId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getFlowViewConfigCacheKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_4

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-interface {v3, p1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-static {v1, v3}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    move-object v3, v2

    :goto_0
    if-eqz v3, :cond_1

    :try_start_0
    invoke-static {v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v1

    new-instance v4, Lcom/adapty/internal/data/cache/CacheRepository$getFlowViewConfig$$inlined$getData$default$1;

    invoke-direct {v4}, Lcom/adapty/internal/data/cache/CacheRepository$getFlowViewConfig$$inlined$getData$default$1;-><init>()V

    invoke-virtual {v4}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_1
    move-object v1, v2

    :goto_1
    if-eqz v1, :cond_3

    invoke-interface {v0, p1, v1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    move-object v1, p1

    goto :goto_2

    :cond_3
    move-object v1, v2

    :cond_4
    :goto_2
    instance-of p1, v1, Lcom/adapty/internal/data/cache/CacheEntity;

    if-nez p1, :cond_5

    move-object v1, v2

    :cond_5
    check-cast v1, Lcom/adapty/internal/data/cache/CacheEntity;

    if-eqz v1, :cond_8

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheEntity;->component1()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/data/models/FlowViewConfig;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheEntity;->component2()I

    move-result v0

    const/4 v1, 0x1

    if-ge v0, v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p1}, Lcom/adapty/internal/data/models/FlowViewConfig;->getViewConfigurationId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_7

    goto :goto_3

    :cond_7
    move-object p1, v2

    :goto_3
    if-eqz p1, :cond_8

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/FlowViewConfig;->getConfig()Ljava/util/Map;

    move-result-object v2

    :cond_8
    :goto_4
    return-object v2
.end method

.method public final getFlowViewConfigFallback(Ljava/lang/String;)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    const-string v0, "viewConfigurationId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getFallbackPaywallsMetaInfo()Lcom/adapty/internal/data/models/FallbackPaywallsInfo;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->fallbackPaywallRetriever:Lcom/adapty/internal/utils/FallbackPaywallRetriever;

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/FallbackPaywallsInfo;->getSource()Lcom/adapty/utils/FileLocation;

    move-result-object v0

    invoke-virtual {v1, v0, p1}, Lcom/adapty/internal/utils/FallbackPaywallRetriever;->getUiSchema(Lcom/adapty/utils/FileLocation;Ljava/lang/String;)Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method

.method public final getIdentityParams()Lcom/adapty/internal/domain/models/IdentityParams;
    .locals 7

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "IDENTITY_PARAMS"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_2

    sget-object v2, Lcom/adapty/internal/domain/models/IdentityParams;->Companion:Lcom/adapty/internal/domain/models/IdentityParams$Companion;

    iget-object v4, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    const-string v5, "CUSTOMER_USER_ID"

    invoke-virtual {v4, v5}, Lcom/adapty/internal/data/cache/PreferenceManager;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    const-string v6, "GP_OBFUSCATED_ACCOUNT_ID"

    invoke-virtual {v5, v6}, Lcom/adapty/internal/data/cache/PreferenceManager;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Lcom/adapty/internal/domain/models/IdentityParams$Companion;->from(Ljava/lang/String;Ljava/lang/String;)Lcom/adapty/internal/domain/models/IdentityParams;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    goto :goto_0

    :cond_1
    move-object v2, v3

    :cond_2
    :goto_0
    instance-of v0, v2, Lcom/adapty/internal/domain/models/IdentityParams;

    if-eqz v0, :cond_3

    check-cast v2, Lcom/adapty/internal/domain/models/IdentityParams;

    return-object v2

    :cond_3
    return-object v3
.end method

.method public final getInstallData()Lcom/adapty/internal/data/models/InstallData;
    .locals 6

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    const-string v1, "INSTALL_DATA"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_4

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v4

    invoke-interface {v4, v1, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-static {v2, v4}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_0

    :cond_0
    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_1

    :try_start_0
    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v2

    new-instance v5, Lcom/adapty/internal/data/cache/CacheRepository$getInstallData$$inlined$getData$default$1;

    invoke-direct {v5}, Lcom/adapty/internal/data/cache/CacheRepository$getInstallData$$inlined$getData$default$1;-><init>()V

    invoke-virtual {v5}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_1
    move-object v2, v3

    :goto_1
    if-eqz v2, :cond_3

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    move-object v2, v0

    goto :goto_2

    :cond_3
    move-object v2, v3

    :cond_4
    :goto_2
    instance-of v0, v2, Lcom/adapty/internal/data/cache/CacheEntity;

    if-nez v0, :cond_5

    move-object v2, v3

    :cond_5
    check-cast v2, Lcom/adapty/internal/data/cache/CacheEntity;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheEntity;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lcom/adapty/internal/data/models/InstallData;

    :cond_6
    return-object v3
.end method

.method public final getInstallRegistrationResponseData()Lcom/adapty/internal/data/models/InstallRegistrationResponseData;
    .locals 6

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    const-string v1, "INSTALL_REGISTRATION_RESPONSE_DATA"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_4

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v4

    invoke-interface {v4, v1, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-static {v2, v4}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_0

    :cond_0
    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_1

    :try_start_0
    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v2

    new-instance v5, Lcom/adapty/internal/data/cache/CacheRepository$getInstallRegistrationResponseData$$inlined$getData$default$1;

    invoke-direct {v5}, Lcom/adapty/internal/data/cache/CacheRepository$getInstallRegistrationResponseData$$inlined$getData$default$1;-><init>()V

    invoke-virtual {v5}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_1
    move-object v2, v3

    :goto_1
    if-eqz v2, :cond_3

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    move-object v2, v0

    goto :goto_2

    :cond_3
    move-object v2, v3

    :cond_4
    :goto_2
    instance-of v0, v2, Lcom/adapty/internal/data/cache/CacheEntity;

    if-nez v0, :cond_5

    move-object v2, v3

    :cond_5
    check-cast v2, Lcom/adapty/internal/data/cache/CacheEntity;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheEntity;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lcom/adapty/internal/data/models/InstallRegistrationResponseData;

    :cond_6
    return-object v3
.end method

.method public final getInstallationMeta()Lcom/adapty/internal/data/models/InstallationMeta;
    .locals 7

    const-class v0, Lcom/adapty/internal/data/models/InstallationMeta;

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    const-string v2, "LAST_SENT_INSTALLATION_META"

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const/4 v4, 0x0

    if-nez v3, :cond_5

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v3

    invoke-static {v3}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v5

    invoke-interface {v5, v2, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_1

    invoke-static {v3, v5}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_0

    :cond_0
    move-object v5, v4

    :goto_0
    if-eqz v5, :cond_1

    :try_start_0
    invoke-static {v3}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v6

    invoke-virtual {v6, v5, v0}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-static {v3}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v0

    new-instance v3, Lcom/adapty/internal/data/cache/CacheRepository$getInstallationMeta$$inlined$getData$1;

    invoke-direct {v3}, Lcom/adapty/internal/data/cache/CacheRepository$getInstallationMeta$$inlined$getData$1;-><init>()V

    invoke-virtual {v3}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v3

    invoke-virtual {v0, v5, v3}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_1
    move-object v0, v4

    :cond_2
    :goto_1
    if-eqz v0, :cond_4

    invoke-interface {v1, v2, v0}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_3

    move-object v3, v0

    goto :goto_2

    :cond_3
    move-object v3, v1

    goto :goto_2

    :cond_4
    move-object v3, v4

    :cond_5
    :goto_2
    instance-of v0, v3, Lcom/adapty/internal/data/models/InstallationMeta;

    if-nez v0, :cond_6

    goto :goto_3

    :cond_6
    move-object v4, v3

    :goto_3
    check-cast v4, Lcom/adapty/internal/data/models/InstallationMeta;

    return-object v4
.end method

.method public final getInstallationMetaId()Ljava/lang/String;
    .locals 3

    const-string v0, "INSTALLATION_META_ID"

    :try_start_0
    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->installationMetaLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    invoke-virtual {p0, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getString$adapty_release(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->installationMetaLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-object v1

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->installationMetaLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    :try_start_1
    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->installationMetaLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    invoke-virtual {p0, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getString$adapty_release(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    :goto_1
    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->installationMetaLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    return-object v0

    :catchall_1
    move-exception v0

    goto :goto_3

    :cond_3
    :goto_2
    :try_start_2
    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->generateUuid()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->saveInstallationMetaId(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    :goto_3
    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->installationMetaLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    throw v0

    :goto_4
    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->installationMetaLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final getLastAppOpenedTime()J
    .locals 7

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "APP_OPENED_TIME"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    if-nez v2, :cond_2

    iget-object v2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v2, v1, v6}, Lcom/adapty/internal/data/cache/PreferenceManager;->getLong(Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/Long;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    goto :goto_0

    :cond_1
    move-object v2, v3

    :cond_2
    :goto_0
    instance-of v0, v2, Ljava/lang/Long;

    if-eqz v0, :cond_3

    move-object v3, v2

    check-cast v3, Ljava/lang/Long;

    :cond_3
    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0

    :cond_4
    return-wide v4
.end method

.method public final getLastRequestedCrossPlacementInfoTime()J
    .locals 7

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "CROSSPLACEMENT_INFO_REQUESTED_TIME"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    if-nez v2, :cond_2

    iget-object v2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v2, v1, v6}, Lcom/adapty/internal/data/cache/PreferenceManager;->getLong(Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/Long;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    goto :goto_0

    :cond_1
    move-object v2, v3

    :cond_2
    :goto_0
    instance-of v0, v2, Ljava/lang/Long;

    if-eqz v0, :cond_3

    move-object v3, v2

    check-cast v3, Ljava/lang/Long;

    :cond_3
    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0

    :cond_4
    return-wide v4
.end method

.method public final getLastSentIp()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "LAST_SENT_IP"

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Lkotlin/Pair;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    check-cast v0, Lkotlin/Pair;

    goto :goto_0

    :cond_0
    move-object v0, v3

    :goto_0
    if-eqz v0, :cond_2

    iget-object v2, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3

    :cond_1
    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_2

    check-cast v0, Ljava/lang/String;

    return-object v0

    :cond_2
    return-object v3
.end method

.method public final getLastWebPaywallOpenedTime()J
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "WEB_PAYWALL_OPENED_TIME"

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/Long;

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/Long;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0

    :cond_1
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public final getLastWebPaywallProfileRefreshStartTime()J
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "WEB_PAYWALL_PROFILE_REFRESH_START_TIME"

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/Long;

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/Long;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0

    :cond_1
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public final getLongValue(Ljava/lang/String;Z)Ljava/lang/Long;
    .locals 2

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-eqz p2, :cond_4

    iget-object p2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_2

    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v1, p1, v0}, Lcom/adapty/internal/data/cache/PreferenceManager;->getLong(Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/Long;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-interface {p2, p1, v1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    move-object v1, p1

    goto :goto_0

    :cond_1
    move-object v1, v0

    :cond_2
    :goto_0
    instance-of p1, v1, Ljava/lang/Long;

    if-eqz p1, :cond_3

    check-cast v1, Ljava/lang/Long;

    return-object v1

    :cond_3
    return-object v0

    :cond_4
    iget-object p2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, Ljava/lang/Long;

    if-eqz p2, :cond_5

    check-cast p1, Ljava/lang/Long;

    return-object p1

    :cond_5
    return-object v0
.end method

.method public final getNetConfig()Lcom/adapty/internal/data/models/NetConfig;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->netConfig:Lcom/adapty/internal/data/models/NetConfig;

    return-object v0
.end method

.method public final getOnboardingVariationId()Ljava/lang/String;
    .locals 1

    const-string v0, "ONBOARDING_VARIATION_ID"

    invoke-virtual {p0, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getString$adapty_release(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getPaywallVariationsFallback(Ljava/lang/String;)Lcom/adapty/internal/data/models/FallbackVariations;
    .locals 3

    const-string v0, "placementId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getFallbackPaywallsMetaInfo()Lcom/adapty/internal/data/models/FallbackPaywallsInfo;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {v0}, Lcom/adapty/internal/data/models/FallbackPaywallsInfo;->getMeta()Lcom/adapty/internal/data/models/FallbackPaywallsInfo$Meta;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/internal/data/models/FallbackPaywallsInfo$Meta;->getDeveloperIds()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    return-object v1

    :cond_1
    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->fallbackPaywallRetriever:Lcom/adapty/internal/utils/FallbackPaywallRetriever;

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/FallbackPaywallsInfo;->getSource()Lcom/adapty/utils/FileLocation;

    move-result-object v0

    invoke-virtual {v1, v0, p1}, Lcom/adapty/internal/utils/FallbackPaywallRetriever;->getPaywall(Lcom/adapty/utils/FileLocation;Ljava/lang/String;)Lcom/adapty/internal/data/models/FallbackVariations;

    move-result-object p1

    return-object p1
.end method

.method public final getProductPALMappings()Lcom/adapty/internal/data/models/ProductPALMappings;
    .locals 3

    const-string v0, "productPALMappingLock.readLock()"

    :try_start_0
    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->productPALMappingLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    invoke-direct {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getProductPALMappingsInternal()Lcom/adapty/internal/data/models/ProductPALMappings;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->productPALMappingLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v2

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-object v1

    :catchall_0
    move-exception v1

    iget-object v2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->productPALMappingLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v2

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw v1
.end method

.method public final getProfile()Lcom/adapty/internal/data/models/ProfileDto;
    .locals 7

    const-class v0, Lcom/adapty/internal/data/models/ProfileDto;

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    const-string v2, "PROFILE"

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const/4 v4, 0x0

    if-nez v3, :cond_5

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v3

    invoke-static {v3}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v5

    invoke-interface {v5, v2, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_1

    invoke-static {v3, v5}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_0

    :cond_0
    move-object v5, v4

    :goto_0
    if-eqz v5, :cond_1

    :try_start_0
    invoke-static {v3}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v6

    invoke-virtual {v6, v5, v0}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-static {v3}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v0

    new-instance v3, Lcom/adapty/internal/data/cache/CacheRepository$getProfile$$inlined$getData$1;

    invoke-direct {v3}, Lcom/adapty/internal/data/cache/CacheRepository$getProfile$$inlined$getData$1;-><init>()V

    invoke-virtual {v3}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v3

    invoke-virtual {v0, v5, v3}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_1
    move-object v0, v4

    :cond_2
    :goto_1
    if-eqz v0, :cond_4

    invoke-interface {v1, v2, v0}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_3

    move-object v3, v0

    goto :goto_2

    :cond_3
    move-object v3, v1

    goto :goto_2

    :cond_4
    move-object v3, v4

    :cond_5
    :goto_2
    instance-of v0, v3, Lcom/adapty/internal/data/models/ProfileDto;

    if-nez v0, :cond_6

    goto :goto_3

    :cond_6
    move-object v4, v3

    :goto_3
    check-cast v4, Lcom/adapty/internal/data/models/ProfileDto;

    return-object v4
.end method

.method public final getProfileId()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "UNSYNCED_PROFILE_ID"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    move-object v0, v3

    :cond_0
    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_1

    const-string v0, "PROFILE_ID"

    invoke-virtual {p0, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getString$adapty_release(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_1
    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_2

    move-object v3, v0

    :cond_2
    if-eqz v3, :cond_3

    return-object v3

    :cond_3
    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->generateUuid()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final getPurchasesHaveBeenSynced()Z
    .locals 5

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "PURCHASES_HAVE_BEEN_SYNCED"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_2

    iget-object v2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v2, v1, v4}, Lcom/adapty/internal/data/cache/PreferenceManager;->getBoolean(Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    goto :goto_0

    :cond_1
    move-object v2, v3

    :cond_2
    :goto_0
    instance-of v0, v2, Ljava/lang/Boolean;

    if-eqz v0, :cond_3

    move-object v3, v2

    check-cast v3, Ljava/lang/Boolean;

    :cond_3
    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    :cond_4
    const/4 v0, 0x0

    return v0
.end method

.method public final getSessionCount()J
    .locals 7

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "SESSION_COUNT"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    if-nez v2, :cond_2

    iget-object v2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v2, v1, v6}, Lcom/adapty/internal/data/cache/PreferenceManager;->getLong(Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/Long;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    goto :goto_0

    :cond_1
    move-object v2, v3

    :cond_2
    :goto_0
    instance-of v0, v2, Ljava/lang/Long;

    if-eqz v0, :cond_3

    move-object v3, v2

    check-cast v3, Ljava/lang/Long;

    :cond_3
    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0

    :cond_4
    return-wide v4
.end method

.method public final getSessionId()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "SESSION_ID"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_2

    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->generateUuid()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v0

    goto :goto_0

    :cond_1
    move-object v2, v3

    :cond_2
    :goto_0
    instance-of v0, v2, Ljava/lang/String;

    if-eqz v0, :cond_3

    check-cast v2, Ljava/lang/String;

    return-object v2

    :cond_3
    return-object v3
.end method

.method public final getString$adapty_release(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v1, p1}, Lcom/adapty/internal/data/cache/PreferenceManager;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-interface {v0, p1, v1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    move-object v1, p1

    goto :goto_0

    :cond_1
    move-object v1, v2

    :cond_2
    :goto_0
    instance-of p1, v1, Ljava/lang/String;

    if-eqz p1, :cond_3

    check-cast v1, Ljava/lang/String;

    return-object v1

    :cond_3
    return-object v2
.end method

.method public final getSyncedPurchases()Ljava/util/Set;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/adapty/internal/data/models/SyncedPurchase;",
            ">;"
        }
    .end annotation

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    const-string v1, "SYNCED_PURCHASES"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_4

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v4

    invoke-interface {v4, v1, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-static {v2, v4}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_0

    :cond_0
    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_1

    :try_start_0
    invoke-static {v2}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v2

    new-instance v5, Lcom/adapty/internal/data/cache/CacheRepository$getSyncedPurchases$$inlined$getData$default$1;

    invoke-direct {v5}, Lcom/adapty/internal/data/cache/CacheRepository$getSyncedPurchases$$inlined$getData$default$1;-><init>()V

    invoke-virtual {v5}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_1
    move-object v2, v3

    :goto_1
    if-eqz v2, :cond_3

    invoke-interface {v0, v1, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    move-object v2, v0

    goto :goto_2

    :cond_3
    move-object v2, v3

    :cond_4
    :goto_2
    instance-of v0, v2, Ljava/util/HashSet;

    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    move-object v3, v2

    :goto_3
    check-cast v3, Ljava/util/HashSet;

    if-nez v3, :cond_6

    sget-object v3, Ly00;->a:Ly00;

    :cond_6
    return-object v3
.end method

.method public final getUnsyncedAuthData()Lkotlin/Pair;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/models/IdentityParams;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "UNSYNCED_PROFILE_ID"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v0, v2

    :cond_0
    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v3, "UNSYNCED_IDENTITY_PARAMS"

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v3, v1, Lcom/adapty/internal/domain/models/IdentityParams;

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    move-object v2, v1

    :goto_0
    check-cast v2, Lcom/adapty/internal/domain/models/IdentityParams;

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v1
.end method

.method public final getUnsyncedValidateData()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->validateDataLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    const-string v1, "validateDataLock.readLock()"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    invoke-direct {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getUnsyncedValidateDataInternal()Ljava/util/Map;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-object v1

    :catchall_0
    move-exception v1

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw v1
.end method

.method public final getVariation(Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/adapty/internal/domain/VariationType;",
            "Ljava/lang/Long;",
            ")",
            "Lcom/adapty/internal/data/models/Variation;"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locales"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationType"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/internal/data/cache/CacheRepository$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    aget p3, v0, p3

    const/4 v0, 0x1

    if-eq p3, v0, :cond_1

    const/4 v1, 0x2

    if-ne p3, v1, :cond_0

    invoke-direct {p0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getFlowCacheKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    invoke-direct {p0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getOnboardingCacheKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getCache$p(Lcom/adapty/internal/data/cache/CacheRepository;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object p3

    invoke-interface {p3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_6

    invoke-static {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->access$getPreferenceManager$p(Lcom/adapty/internal/data/cache/CacheRepository;)Lcom/adapty/internal/data/cache/PreferenceManager;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getPref$p(Lcom/adapty/internal/data/cache/PreferenceManager;)Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-interface {v3, p1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-static {v1, v3}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$isNotEmpty(Lcom/adapty/internal/data/cache/PreferenceManager;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_1

    :cond_2
    move-object v3, v2

    :goto_1
    if-eqz v3, :cond_3

    :try_start_0
    invoke-static {v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->access$getGson$p(Lcom/adapty/internal/data/cache/PreferenceManager;)LTi0;

    move-result-object v1

    new-instance v4, Lcom/adapty/internal/data/cache/CacheRepository$getVariation$$inlined$getData$default$1;

    invoke-direct {v4}, Lcom/adapty/internal/data/cache/CacheRepository$getVariation$$inlined$getData$default$1;-><init>()V

    invoke-virtual {v4}, LRg2;->getType()Ljava/lang/reflect/Type;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, LTi0;->e(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    :cond_3
    move-object v1, v2

    :goto_2
    if-eqz v1, :cond_5

    invoke-interface {p3, p1, v1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_4

    goto :goto_3

    :cond_4
    move-object v1, p1

    goto :goto_3

    :cond_5
    move-object v1, v2

    :cond_6
    :goto_3
    instance-of p1, v1, Lcom/adapty/internal/data/cache/CacheEntity;

    if-nez p1, :cond_7

    move-object v1, v2

    :cond_7
    check-cast v1, Lcom/adapty/internal/data/cache/CacheEntity;

    if-eqz v1, :cond_d

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheEntity;->component1()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/data/models/Variation;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheEntity;->component2()I

    move-result p3

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheEntity;->component3()J

    move-result-wide v3

    if-ge p3, v0, :cond_8

    goto :goto_5

    :cond_8
    if-eqz p4, :cond_9

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sub-long/2addr v0, v3

    invoke-virtual {p4}, Ljava/lang/Long;->longValue()J

    move-result-wide p3

    cmp-long p3, v0, p3

    if-lez p3, :cond_9

    goto :goto_5

    :cond_9
    check-cast p2, Ljava/lang/Iterable;

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_a
    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_b

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/String;

    invoke-static {p4}, Lcom/adapty/internal/utils/UtilsKt;->extractLanguageCode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    if-eqz p4, :cond_a

    invoke-interface {p3, p4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_b
    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->getLanguageCode(Lcom/adapty/internal/data/models/Variation;)Ljava/lang/String;

    move-result-object p2

    invoke-interface {p3, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_c

    goto :goto_5

    :cond_c
    move-object v2, p1

    :cond_d
    :goto_5
    return-object v2
.end method

.method public final hasLocalProfile()Z
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    const-string v1, "PROFILE"

    invoke-virtual {v0, v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->contains(Ljava/lang/String;)Z

    move-result v0

    return v0
.end method

.method public final incrementSessionCount()V
    .locals 5

    invoke-virtual {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getSessionCount()J

    move-result-wide v0

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iget-object v3, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v4, "SESSION_COUNT"

    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v2, v4, v0, v1}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveLong(Ljava/lang/String;J)Z

    return-void
.end method

.method public final prepareIdentityParamsToSync(Lcom/adapty/internal/domain/models/IdentityParams;)V
    .locals 2

    const-string v0, "UNSYNCED_IDENTITY_PARAMS"

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getIdentityParams()Lcom/adapty/internal/domain/models/IdentityParams;

    move-result-object v1

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v1, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public final prepareProfileIdToSync()V
    .locals 3

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "UNSYNCED_PROFILE_ID"

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const-string v0, "PROFILE_ID"

    invoke-virtual {p0, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getString$adapty_release(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {}, Lcom/adapty/internal/utils/UtilsKt;->generateUuid()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-void
.end method

.method public final removeUnsyncedValidateData(Ljava/lang/String;)V
    .locals 9

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->validateDataLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    const-string v0, "validateDataLock.writeLock()"

    invoke-static {v1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    invoke-direct {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getUnsyncedValidateDataInternal()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {p1, v0}, LfW0;->k0(Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;

    move-result-object v3

    const-string p1, "UNSYNCED_VALIDATE_DATA"

    new-instance v2, Lcom/adapty/internal/data/cache/CacheEntity;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    invoke-direct/range {v2 .. v8}, Lcom/adapty/internal/data/cache/CacheEntity;-><init>(Ljava/lang/Object;IJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, p1, v2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-static {v1}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-void

    :goto_1
    invoke-static {v1}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw p1
.end method

.method public final saveAnalyticsData(Lcom/adapty/internal/data/models/AnalyticsData;Z)V
    .locals 1

    const-string v0, "data"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->getAnalyticsKey(Z)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p2, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final saveAppKey(Ljava/lang/String;)V
    .locals 2

    const-string v0, "appKey"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    const-string v1, "APP_KEY"

    invoke-virtual {v0, v1, p1}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveString(Ljava/lang/String;Ljava/lang/String;)Z

    return-void
.end method

.method public final saveCrossPlacementInfo(Lcom/adapty/internal/data/models/CrossPlacementInfo;)V
    .locals 9

    const-string v1, "crossPlacementInfoLock.writeLock()"

    const-string v0, "crossPlacementInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    invoke-direct {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getCrossPlacementInfoInternal()Lcom/adapty/internal/data/models/CrossPlacementInfo;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->getVersion()J

    move-result-wide v2

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    const-wide/16 v2, -0x1

    :goto_0
    invoke-virtual {p1}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->getVersion()J

    move-result-wide v4

    cmp-long v0, v4, v2

    if-lez v0, :cond_1

    const-string v0, "CROSS_PLACEMENT_INFO"

    new-instance v2, Lcom/adapty/internal/data/cache/CacheEntity;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    move-object v3, p1

    invoke-direct/range {v2 .. v8}, Lcom/adapty/internal/data/cache/CacheEntity;-><init>(Ljava/lang/Object;IJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, v0, v2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    iget-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object p1

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-void

    :goto_1
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw p1
.end method

.method public final saveCrossPlacementInfoFromPaywall(Lcom/adapty/internal/data/models/CrossPlacementInfo;)V
    .locals 9

    const-string v1, "crossPlacementInfoLock.writeLock()"

    const-string v0, "crossPlacementInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    const-string v0, "CROSS_PLACEMENT_INFO"

    new-instance v2, Lcom/adapty/internal/data/cache/CacheEntity;

    invoke-direct {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getCrossPlacementInfoInternal()Lcom/adapty/internal/data/models/CrossPlacementInfo;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->getPlacementWithVariationMap()Ljava/util/Map;

    move-result-object v4

    const/4 v7, 0x2

    const/4 v8, 0x0

    const-wide/16 v5, 0x0

    invoke-static/range {v3 .. v8}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->copy$default(Lcom/adapty/internal/data/models/CrossPlacementInfo;Ljava/util/Map;JILjava/lang/Object;)Lcom/adapty/internal/data/models/CrossPlacementInfo;

    move-result-object v3

    if-eqz v3, :cond_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    move-object v3, p1

    :goto_0
    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    invoke-direct/range {v2 .. v8}, Lcom/adapty/internal/data/cache/CacheEntity;-><init>(Ljava/lang/Object;IJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, v0, v2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object p1

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-void

    :goto_1
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw p1
.end method

.method public final saveExternalAnalyticsEnabled(Z)V
    .locals 3

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v2, "EXTERNAL_ANALYTICS_ENABLED"

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v0, v2, p1}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveBoolean(Ljava/lang/String;Z)Z

    return-void
.end method

.method public final saveFallback(Lcom/adapty/utils/FileLocation;)V
    .locals 2

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->fallbackPaywallRetriever:Lcom/adapty/internal/utils/FallbackPaywallRetriever;

    invoke-virtual {v1, p1}, Lcom/adapty/internal/utils/FallbackPaywallRetriever;->getMetaInfo(Lcom/adapty/utils/FileLocation;)Lcom/adapty/internal/data/models/FallbackPaywallsInfo;

    move-result-object p1

    const-string v1, "FALLBACK_FILE"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final saveFlowViewConfig(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "flowId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewConfigurationId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getFlowViewConfigCacheKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Lcom/adapty/internal/data/cache/CacheEntity;

    new-instance v1, Lcom/adapty/internal/data/models/FlowViewConfig;

    invoke-direct {v1, p2, p3}, Lcom/adapty/internal/data/models/FlowViewConfig;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v2, 0x1

    const-wide/16 v3, 0x0

    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/data/cache/CacheEntity;-><init>(Ljava/lang/Object;IJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, p1, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final saveInstallData(Lcom/adapty/internal/data/models/InstallData;)V
    .locals 8

    const-string v0, "installData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/internal/data/cache/CacheEntity;

    const/4 v6, 0x6

    const/4 v7, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    move-object v2, p1

    invoke-direct/range {v1 .. v7}, Lcom/adapty/internal/data/cache/CacheEntity;-><init>(Ljava/lang/Object;IJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const-string p1, "INSTALL_DATA"

    invoke-direct {p0, p1, v1}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final saveInstallRegistrationResponseData(Lcom/adapty/internal/data/models/InstallRegistrationResponseData;)V
    .locals 9

    const-string v0, "installRegistrationResponseData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/data/cache/CacheRepository$saveInstallRegistrationResponseData$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lcom/adapty/internal/data/cache/CacheRepository$saveInstallRegistrationResponseData$1;-><init>(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/models/InstallRegistrationResponseData;LyF;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    new-instance v2, Lcom/adapty/internal/data/cache/CacheEntity;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    move-object v3, p1

    invoke-direct/range {v2 .. v8}, Lcom/adapty/internal/data/cache/CacheEntity;-><init>(Ljava/lang/Object;IJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const-string p1, "INSTALL_REGISTRATION_RESPONSE_DATA"

    invoke-direct {p0, p1, v2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final saveInstallRegistrationResponseError(Lcom/adapty/errors/AdaptyError;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/data/cache/CacheRepository$saveInstallRegistrationResponseError$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lcom/adapty/internal/data/cache/CacheRepository$saveInstallRegistrationResponseError$1;-><init>(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/errors/AdaptyError;LyF;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    return-void
.end method

.method public final saveLastAppOpenedTime(J)V
    .locals 3

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v2, "APP_OPENED_TIME"

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v0, v2, p1, p2}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveLong(Ljava/lang/String;J)Z

    return-void
.end method

.method public final saveLastRequestedCrossPlacementInfoTime(J)V
    .locals 3

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v2, "CROSSPLACEMENT_INFO_REQUESTED_TIME"

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v0, v2, p1, p2}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveLong(Ljava/lang/String;J)Z

    return-void
.end method

.method public final saveLastSentInstallationMeta(Lcom/adapty/internal/data/models/InstallationMeta;)V
    .locals 1

    const-string v0, "installationMeta"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "LAST_SENT_INSTALLATION_META"

    invoke-direct {p0, v0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final saveLastSentIp(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "ip"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    if-nez p2, :cond_0

    invoke-virtual {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object p2

    :cond_0
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string p1, "LAST_SENT_IP"

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final saveLastWebPaywallOpenedTime(J)V
    .locals 1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iget-object p2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v0, "WEB_PAYWALL_OPENED_TIME"

    invoke-interface {p2, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final saveLastWebPaywallProfileRefreshStartTime(J)V
    .locals 1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iget-object p2, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v0, "WEB_PAYWALL_PROFILE_REFRESH_START_TIME"

    invoke-interface {p2, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final saveOnboardingVariationId(Ljava/lang/String;)V
    .locals 2

    const-string v0, "onboardingVariationId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v1, "ONBOARDING_VARIATION_ID"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v0, v1, p1}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveString(Ljava/lang/String;Ljava/lang/String;)Z

    return-void
.end method

.method public final saveProductPALMappings(Lcom/adapty/internal/data/models/ProductPALMappings;)V
    .locals 9

    const-string v1, "productPALMappingLock.writeLock()"

    const-string v0, "productPALMappings"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->productPALMappingLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    const-string v0, "PRODUCT_PAL_MAPPINGS"

    new-instance v2, Lcom/adapty/internal/data/cache/CacheEntity;

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v4, 0x2

    const-wide/16 v5, 0x0

    move-object v3, p1

    invoke-direct/range {v2 .. v8}, Lcom/adapty/internal/data/cache/CacheEntity;-><init>(Ljava/lang/Object;IJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, v0, v2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->productPALMappingLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object p1

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->productPALMappingLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw p1
.end method

.method public final saveProductPALMappingsFromPaywall(Ljava/util/Collection;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Lcom/adapty/internal/data/models/ProductDto;",
            ">;)V"
        }
    .end annotation

    const-string v1, "productPALMappingLock.writeLock()"

    const-string v0, "products"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->productPALMappingLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    invoke-direct {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getProductPALMappingsInternal()Lcom/adapty/internal/data/models/ProductPALMappings;

    move-result-object v0

    check-cast p1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/internal/data/models/ProductDto;

    invoke-virtual {v3}, Lcom/adapty/internal/data/models/ProductDto;->getVendorProductId()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_1

    const/4 v3, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Lcom/adapty/internal/data/models/ProductDto;->getVendorProductId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3}, Lcom/adapty/internal/data/models/ProductDto;->getBasePlanId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lcom/adapty/internal/utils/UtilsKt;->combinedProductId(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lcom/adapty/internal/data/models/ProductPALMappings$Item;

    invoke-virtual {v3}, Lcom/adapty/internal/data/models/ProductDto;->getAccessLevelId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3}, Lcom/adapty/internal/data/models/ProductDto;->getProductType()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v5, v6, v3}, Lcom/adapty/internal/data/models/ProductPALMappings$Item;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_1
    if-eqz v3, :cond_0

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_3

    :cond_2
    invoke-static {v2}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object p1

    new-instance v2, Lcom/adapty/internal/data/models/ProductPALMappings;

    invoke-direct {v2, p1}, Lcom/adapty/internal/data/models/ProductPALMappings;-><init>(Ljava/util/Map;)V

    const-string p1, "PRODUCT_PAL_MAPPINGS"

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/ProductPALMappings;->getItems()Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v2}, Lcom/adapty/internal/data/models/ProductPALMappings;->getItems()Ljava/util/Map;

    move-result-object v4

    invoke-static {v3, v4}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/adapty/internal/data/models/ProductPALMappings;->copy(Ljava/util/Map;)Lcom/adapty/internal/data/models/ProductPALMappings;

    move-result-object v0

    if-eqz v0, :cond_3

    move-object v3, v0

    goto :goto_2

    :cond_3
    move-object v3, v2

    :goto_2
    new-instance v2, Lcom/adapty/internal/data/cache/CacheEntity;

    const/4 v4, 0x2

    const-wide/16 v5, 0x0

    const/4 v7, 0x4

    const/4 v8, 0x0

    invoke-direct/range {v2 .. v8}, Lcom/adapty/internal/data/cache/CacheEntity;-><init>(Ljava/lang/Object;IJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, p1, v2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->productPALMappingLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object p1

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-void

    :goto_3
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->productPALMappingLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw p1
.end method

.method public final saveRequestOrResponseLatestData$adapty_release(Ljava/util/Map;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "map"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v3, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v3, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveStrings(Ljava/util/Map;)Z

    return-void
.end method

.method public final saveSyncedPurchases(Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lcom/adapty/internal/data/models/SyncedPurchase;",
            ">;)V"
        }
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "SYNCED_PURCHASES"

    invoke-direct {p0, v0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final saveUnsyncedValidateData(Ljava/lang/String;Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;)V
    .locals 10

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "validateData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->validateDataLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    const-string v0, "validateDataLock.writeLock()"

    invoke-static {v1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    invoke-direct {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getUnsyncedValidateDataInternal()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lt00;->a:Lt00;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v2}, LfW0;->o0(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v4

    const-string p1, "UNSYNCED_VALIDATE_DATA"

    new-instance v3, Lcom/adapty/internal/data/cache/CacheEntity;

    const/4 v8, 0x6

    const/4 v9, 0x0

    const/4 v5, 0x0

    const-wide/16 v6, 0x0

    invoke-direct/range {v3 .. v9}, Lcom/adapty/internal/data/cache/CacheEntity;-><init>(Ljava/lang/Object;IJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-direct {p0, p1, v3}, Lcom/adapty/internal/data/cache/CacheRepository;->saveData(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v1}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-void

    :goto_1
    invoke-static {v1}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw p1
.end method

.method public final saveVariation(Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V
    .locals 1

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variation"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p2, Lcom/adapty/internal/data/models/Onboarding;

    if-eqz v0, :cond_0

    check-cast p2, Lcom/adapty/internal/data/models/Onboarding;

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveOnboarding(Ljava/lang/String;Lcom/adapty/internal/data/models/Onboarding;)V

    return-void

    :cond_0
    instance-of v0, p2, Lcom/adapty/internal/data/models/FlowDto;

    if-eqz v0, :cond_1

    check-cast p2, Lcom/adapty/internal/data/models/FlowDto;

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveFlow(Ljava/lang/String;Lcom/adapty/internal/data/models/FlowDto;)V

    :cond_1
    return-void
.end method

.method public final setLongValue(Ljava/lang/String;JZ)V
    .locals 2

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p4, :cond_0

    iget-object p4, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {p4, p1, p2, p3}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveLong(Ljava/lang/String;J)Z

    :cond_0
    return-void
.end method

.method public final setNetConfig(Lcom/adapty/internal/data/models/NetConfig;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->netConfig:Lcom/adapty/internal/data/models/NetConfig;

    return-void
.end method

.method public final setPurchasesHaveBeenSynced(Z)V
    .locals 3

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v2, "PURCHASES_HAVE_BEEN_SYNCED"

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->preferenceManager:Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v0, v2, p1}, Lcom/adapty/internal/data/cache/PreferenceManager;->saveBoolean(Ljava/lang/String;Z)Z

    return-void
.end method

.method public final subscribeOnInstallRegistration()Ly90;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->installRegistration:LS31;

    new-instance v1, LO90;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LO90;-><init>(Ly90;I)V

    return-object v1
.end method

.method public final subscribeOnProfileChanges()LS31;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LS31;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/data/cache/CacheRepository;->currentProfile:LS31;

    return-object v0
.end method

.method public final updateDataOnCreateProfile(Lcom/adapty/internal/data/models/ProfileDto;Lcom/adapty/internal/data/models/InstallationMeta;Lcom/adapty/internal/utils/ProfileStateChange;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/models/ProfileDto;",
            "Lcom/adapty/internal/data/models/InstallationMeta;",
            "Lcom/adapty/internal/utils/ProfileStateChange;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;

    iget v1, v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;

    invoke-direct {v0, p0, p4}, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;-><init>(Lcom/adapty/internal/data/cache/CacheRepository;LyF;)V

    :goto_0
    iget-object p4, v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;->label:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;->L$2:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Lcom/adapty/internal/data/models/InstallationMeta;

    iget-object p1, v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;->L$1:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/internal/data/models/ProfileDto;

    iget-object p3, v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;->L$0:Ljava/lang/Object;

    check-cast p3, Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p4, Lcom/adapty/internal/utils/ProfileStateChange;->OUTDATED:Lcom/adapty/internal/utils/ProfileStateChange;

    if-ne p3, p4, :cond_3

    return-object v3

    :cond_3
    sget-object p4, Lcom/adapty/internal/utils/ProfileStateChange;->NEW:Lcom/adapty/internal/utils/ProfileStateChange;

    sget-object v2, Lcom/adapty/internal/utils/ProfileStateChange;->IDENTIFIED_TO_ANOTHER:Lcom/adapty/internal/utils/ProfileStateChange;

    filled-new-array {p4, v2}, [Lcom/adapty/internal/utils/ProfileStateChange;

    move-result-object p4

    invoke-static {p4}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p4

    invoke-interface {p4, p3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_4

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/ProfileDto;->getProfileId()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p0, p4}, Lcom/adapty/internal/data/cache/CacheRepository;->onNewProfileIdReceived(Ljava/lang/String;)V

    :cond_4
    if-nez p3, :cond_5

    invoke-virtual {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getCustomerUserId()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/ProfileDto;->getCustomerUserId()Ljava/lang/String;

    move-result-object p4

    invoke-static {p3, p4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_6

    :cond_5
    invoke-virtual {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->clearSyncedPurchases()V

    :cond_6
    invoke-virtual {p1}, Lcom/adapty/internal/data/models/ProfileDto;->getCustomerUserId()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p0, p3}, Lcom/adapty/internal/data/cache/CacheRepository;->saveCustomerUserId(Ljava/lang/String;)V

    iput-object p0, v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;->L$2:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/internal/data/cache/CacheRepository$updateDataOnCreateProfile$1;->label:I

    invoke-direct {p0, p1, v0}, Lcom/adapty/internal/data/cache/CacheRepository;->saveProfile(Lcom/adapty/internal/data/models/ProfileDto;LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_7

    return-object v1

    :cond_7
    move-object p3, p0

    :goto_1
    iget-object p4, p3, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v0, "UNSYNCED_PROFILE_ID"

    invoke-virtual {p4, v0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/ProfileDto;->getCustomerUserId()Ljava/lang/String;

    move-result-object p1

    iget-object p4, p3, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v0, "UNSYNCED_IDENTITY_PARAMS"

    invoke-interface {p4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    instance-of v1, p4, Lcom/adapty/internal/domain/models/IdentityParams;

    const/4 v2, 0x0

    if-nez v1, :cond_8

    move-object p4, v2

    :cond_8
    check-cast p4, Lcom/adapty/internal/domain/models/IdentityParams;

    if-eqz p4, :cond_9

    invoke-virtual {p4}, Lcom/adapty/internal/domain/models/IdentityParams;->getCustomerUserId()Ljava/lang/String;

    move-result-object v2

    :cond_9
    invoke-static {p1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a

    iget-object p1, p3, Lcom/adapty/internal/data/cache/CacheRepository;->cache:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    invoke-virtual {p3, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveLastSentInstallationMeta(Lcom/adapty/internal/data/models/InstallationMeta;)V

    return-object v3
.end method

.method public final updateOnProfileReceived(Lcom/adapty/internal/data/models/ProfileDto;Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/models/ProfileDto;",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    if-eqz p2, :cond_1

    invoke-virtual {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/ProfileDto;->getTimestamp()Ljava/lang/Long;

    move-result-object p2

    const-wide/16 v0, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {p2, v0, v1, v2, v3}, Lcom/adapty/internal/utils/UtilsKt;->orDefault$default(Ljava/lang/Long;JILjava/lang/Object;)J

    move-result-wide v4

    invoke-virtual {p0}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfile()Lcom/adapty/internal/data/models/ProfileDto;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/ProfileDto;->getTimestamp()Ljava/lang/Long;

    move-result-object p2

    goto :goto_0

    :cond_0
    move-object p2, v3

    :goto_0
    invoke-static {p2, v0, v1, v2, v3}, Lcom/adapty/internal/utils/UtilsKt;->orDefault$default(Ljava/lang/Long;JILjava/lang/Object;)J

    move-result-wide v0

    cmp-long p2, v4, v0

    if-gez p2, :cond_1

    return-object p1

    :cond_1
    invoke-direct {p0, p1, p3}, Lcom/adapty/internal/data/cache/CacheRepository;->saveProfile(Lcom/adapty/internal/data/models/ProfileDto;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
