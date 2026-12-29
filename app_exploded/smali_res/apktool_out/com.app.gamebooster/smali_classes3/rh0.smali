.class public abstract Lrh0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lld;

.field public static final b:Lmd;

.field public static final c:Lnd;

.field public static final d:Lod;

.field public static final e:Lld;

.field public static final f:Lmd;

.field public static final g:Lnd;

.field public static final h:Lod;

.field public static final i:[Ljava/lang/Class;

.field public static final j:La91;

.field public static final k:Le91;

.field public static final l:Lf91;

.field public static final m:Ljava/lang/Object;

.field public static volatile n:LQ71;

.field public static volatile o:LK71;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 9

    new-instance v0, Lld;

    const/high16 v1, 0x7f800000    # Float.POSITIVE_INFINITY

    invoke-direct {v0, v1}, Lld;-><init>(F)V

    sput-object v0, Lrh0;->a:Lld;

    new-instance v0, Lmd;

    invoke-direct {v0, v1, v1}, Lmd;-><init>(FF)V

    sput-object v0, Lrh0;->b:Lmd;

    new-instance v0, Lnd;

    invoke-direct {v0, v1, v1, v1}, Lnd;-><init>(FFF)V

    sput-object v0, Lrh0;->c:Lnd;

    new-instance v0, Lod;

    invoke-direct {v0, v1, v1, v1, v1}, Lod;-><init>(FFFF)V

    sput-object v0, Lrh0;->d:Lod;

    new-instance v0, Lld;

    const/high16 v1, -0x800000    # Float.NEGATIVE_INFINITY

    invoke-direct {v0, v1}, Lld;-><init>(F)V

    sput-object v0, Lrh0;->e:Lld;

    new-instance v0, Lmd;

    invoke-direct {v0, v1, v1}, Lmd;-><init>(FF)V

    sput-object v0, Lrh0;->f:Lmd;

    new-instance v0, Lnd;

    invoke-direct {v0, v1, v1, v1}, Lnd;-><init>(FFF)V

    sput-object v0, Lrh0;->g:Lnd;

    new-instance v0, Lod;

    invoke-direct {v0, v1, v1, v1, v1}, Lod;-><init>(FFFF)V

    sput-object v0, Lrh0;->h:Lod;

    const-class v7, Landroid/util/Size;

    const-class v8, Landroid/util/SizeF;

    const-class v2, Ljava/io/Serializable;

    const-class v3, Landroid/os/Parcelable;

    const-class v4, Ljava/lang/String;

    const-class v5, Landroid/util/SparseArray;

    const-class v6, Landroid/os/Binder;

    filled-new-array/range {v2 .. v8}, [Ljava/lang/Class;

    move-result-object v0

    sput-object v0, Lrh0;->i:[Ljava/lang/Class;

    new-instance v0, La91;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lrh0;->j:La91;

    new-instance v0, Le91;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lrh0;->k:Le91;

    new-instance v0, Lf91;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lrh0;->l:Lf91;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lrh0;->m:Ljava/lang/Object;

    return-void
.end method

.method public static final A(Le92;I)LIH1;
    .locals 4

    iget-object v0, p0, Le92;->a:LZ82;

    iget-object v1, p0, Le92;->b:LS21;

    iget-object v2, v0, LZ82;->a:Lwd;

    iget-object v2, v2, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1, p1}, LS21;->d(I)I

    move-result v2

    if-eqz p1, :cond_1

    add-int/lit8 v3, p1, -0x1

    invoke-virtual {v1, v3}, LS21;->d(I)I

    move-result v3

    if-eq v2, v3, :cond_2

    :cond_1
    iget-object v0, v0, LZ82;->a:Lwd;

    iget-object v0, v0, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-eq p1, v0, :cond_3

    add-int/lit8 v0, p1, 0x1

    invoke-virtual {v1, v0}, LS21;->d(I)I

    move-result v0

    if-eq v2, v0, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p0, p1}, Le92;->a(I)LIH1;

    move-result-object p0

    return-object p0

    :cond_3
    :goto_0
    invoke-virtual {p0, p1}, Le92;->h(I)LIH1;

    move-result-object p0

    return-object p0
.end method

.method public static final B()V
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Invalid applier"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final C(Landroidx/compose/ui/node/LayoutNode;)Z
    .locals 3

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->d:LrJ0;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v2, 0x2

    if-eq v0, v2, :cond_3

    const/4 v2, 0x3

    if-eq v0, v2, :cond_2

    const/4 v1, 0x4

    if-ne v0, v1, :cond_1

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0}, Lrh0;->C(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result p0

    return p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "no parent for idle node"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_2
    return v1

    :cond_3
    const/4 p0, 0x0

    return p0
.end method

.method public static D(B)Z
    .locals 1

    const/16 v0, -0x41

    if-le p0, v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final E(Lh11;LcF0;LZL0;LFg1;Z)Lh11;
    .locals 1

    new-instance v0, LcM0;

    invoke-direct {v0, p1, p2, p3, p4}, LcM0;-><init>(Lte0;LZL0;LFg1;Z)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final F(JJF)J
    .locals 4

    const/16 v0, 0x20

    shr-long v1, p0, v0

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    shr-long v2, p2, v0

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    invoke-static {v1, v2, p4}, LeM;->a0(FFF)F

    move-result v1

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    and-long p1, p2, v2

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    invoke-static {p0, p1, p4}, LeM;->a0(FFF)F

    move-result p0

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p3, p0

    shl-long p0, p1, v0

    and-long p2, p3, v2

    or-long/2addr p0, p2

    return-wide p0
.end method

.method public static G(IILGc2;Landroid/view/MotionEvent;JFFLzX1;)LFc2;
    .locals 4

    const-string v0, "touchEventCoalescingKeyHelper"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p8, p8, LzX1;->a:Ljava/lang/Object;

    check-cast p8, Landroid/util/SparseIntArray;

    sget-object v0, LFc2;->f:Luq1;

    invoke-virtual {v0}, Luq1;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LFc2;

    if-nez v0, :cond_0

    new-instance v0, LFc2;

    invoke-direct {v0}, Ld20;-><init>()V

    :cond_0
    invoke-static {p3}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v1

    invoke-virtual {v0, p0, p1, v1, v2}, Ld20;->init(IIJ)V

    const-wide/high16 p0, -0x8000000000000000L

    cmp-long p0, p4, p0

    const/4 p1, 0x0

    const/4 v1, 0x1

    if-eqz p0, :cond_1

    move p0, v1

    goto :goto_0

    :cond_1
    move p0, p1

    :goto_0
    const-string v2, "Gesture start time must be initialized"

    invoke-static {p0, v2}, Lcom/facebook/react/bridge/SoftAssertions;->assertCondition(ZLjava/lang/String;)V

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getAction()I

    move-result p0

    and-int/lit16 p0, p0, 0xff

    if-eqz p0, :cond_8

    if-eq p0, v1, :cond_7

    const/4 v2, 0x2

    const/4 v3, -0x1

    if-eq p0, v2, :cond_5

    const/4 v2, 0x3

    if-eq p0, v2, :cond_4

    const/4 v2, 0x5

    if-eq p0, v2, :cond_2

    const/4 v2, 0x6

    if-eq p0, v2, :cond_2

    goto :goto_1

    :cond_2
    long-to-int p0, p4

    invoke-virtual {p8, p0, v3}, Landroid/util/SparseIntArray;->get(II)I

    move-result p4

    if-eq p4, v3, :cond_3

    add-int/2addr p4, v1

    invoke-virtual {p8, p0, p4}, Landroid/util/SparseIntArray;->put(II)V

    goto :goto_1

    :cond_3
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "Tried to increment non-existent cookie"

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4
    long-to-int p0, p4

    invoke-virtual {p8, p0}, Landroid/util/SparseIntArray;->delete(I)V

    goto :goto_1

    :cond_5
    long-to-int p0, p4

    invoke-virtual {p8, p0, v3}, Landroid/util/SparseIntArray;->get(II)I

    move-result p0

    if-eq p0, v3, :cond_6

    const p1, 0xffff

    and-int/2addr p0, p1

    int-to-short p1, p0

    goto :goto_1

    :cond_6
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "Tried to get non-existent cookie"

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_7
    long-to-int p0, p4

    invoke-virtual {p8, p0}, Landroid/util/SparseIntArray;->delete(I)V

    goto :goto_1

    :cond_8
    long-to-int p0, p4

    invoke-virtual {p8, p0, p1}, Landroid/util/SparseIntArray;->put(II)V

    :goto_1
    invoke-static {p3}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object p0

    iput-object p0, v0, LFc2;->a:Landroid/view/MotionEvent;

    iput-object p2, v0, LFc2;->b:LGc2;

    iput-short p1, v0, LFc2;->c:S

    iput p6, v0, LFc2;->d:F

    iput p7, v0, LFc2;->e:F

    return-object v0
.end method

.method public static H(JLwd;ZLjV0;)V
    .locals 6

    const-wide v0, 0xffffffffL

    if-eqz p3, :cond_7

    sget p3, Lv92;->c:I

    const/16 p3, 0x20

    shr-long v2, p0, p3

    long-to-int p3, v2

    and-long v2, p0, v0

    long-to-int v2, v2

    const/16 v3, 0xa

    if-lez p3, :cond_0

    invoke-static {p2, p3}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    move-result v4

    goto :goto_0

    :cond_0
    move v4, v3

    :goto_0
    iget-object v5, p2, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v2, v5, :cond_1

    invoke-static {p2, v2}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v3

    :cond_1
    invoke-static {v4}, Lsh0;->N(I)Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-static {v3}, Lsh0;->M(I)Z

    move-result v5

    if-nez v5, :cond_2

    invoke-static {v3}, Lsh0;->L(I)Z

    move-result v5

    if-eqz v5, :cond_4

    :cond_2
    invoke-static {v4}, Ljava/lang/Character;->charCount(I)I

    move-result p0

    sub-int/2addr p3, p0

    if-eqz p3, :cond_3

    invoke-static {p2, p3}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    move-result v4

    invoke-static {v4}, Lsh0;->N(I)Z

    move-result p0

    if-nez p0, :cond_2

    :cond_3
    invoke-static {p3, v2}, Lbv2;->g(II)J

    move-result-wide p0

    goto :goto_1

    :cond_4
    invoke-static {v3}, Lsh0;->N(I)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-static {v4}, Lsh0;->M(I)Z

    move-result v5

    if-nez v5, :cond_5

    invoke-static {v4}, Lsh0;->L(I)Z

    move-result v4

    if-eqz v4, :cond_7

    :cond_5
    invoke-static {v3}, Ljava/lang/Character;->charCount(I)I

    move-result p0

    add-int/2addr v2, p0

    iget-object p0, p2, Lwd;->b:Ljava/lang/String;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p0

    if-eq v2, p0, :cond_6

    invoke-static {p2, v2}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v3

    invoke-static {v3}, Lsh0;->N(I)Z

    move-result p0

    if-nez p0, :cond_5

    :cond_6
    invoke-static {p3, v2}, Lbv2;->g(II)J

    move-result-wide p0

    :cond_7
    :goto_1
    new-instance p2, LeS1;

    and-long/2addr v0, p0

    long-to-int p3, v0

    invoke-direct {p2, p3, p3}, LeS1;-><init>(II)V

    invoke-static {p0, p1}, Lv92;->d(J)I

    move-result p0

    new-instance p1, LUQ;

    const/4 p3, 0x0

    invoke-direct {p1, p0, p3}, LUQ;-><init>(II)V

    const/4 p0, 0x2

    new-array p0, p0, [LfZ;

    aput-object p2, p0, p3

    const/4 p2, 0x1

    aput-object p1, p0, p2

    new-instance p1, Ltj0;

    invoke-direct {p1, p0}, Ltj0;-><init>([LfZ;)V

    invoke-virtual {p4, p1}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static final I(Ljava/io/File;)Ljava/lang/String;
    .locals 3

    const-string v0, "root"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/io/File;

    const-string v1, "data"

    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    new-instance v0, Ljava/io/File;

    const-string v1, "logs"

    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-static {v0}, Lrh0;->s(Ljava/io/File;)Z

    new-instance v0, Ljava/io/File;

    const-string v2, "rules"

    invoke-direct {v0, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-static {v0}, Lrh0;->s(Ljava/io/File;)Z

    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    const-string v0, "getAbsolutePath(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final J(Landroid/database/Cursor;)Ljava/util/List;
    .locals 11

    const-string v0, "id"

    invoke-interface {p0, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v0

    const-string v1, "seq"

    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    const-string v2, "from"

    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v2

    const-string v3, "to"

    invoke-interface {p0, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-static {}, LUv2;->x()LXO0;

    move-result-object v4

    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v5

    if-eqz v5, :cond_0

    new-instance v5, Ld52;

    invoke-interface {p0, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v6

    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v7

    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v8

    const-string v9, "cursor.getString(fromColumnIndex)"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v9

    const-string v10, "cursor.getString(toColumnIndex)"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v5, v6, v8, v7, v9}, Ld52;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    invoke-virtual {v4, v5}, LXO0;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-static {v4}, LUv2;->n(LXO0;)LXO0;

    move-result-object p0

    invoke-static {p0}, Ltz;->n1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static final K(Lce0;Ljava/lang/String;Z)Le52;
    .locals 11

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PRAGMA index_xinfo(`"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "`)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lce0;->V(Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p0

    :try_start_0
    const-string v0, "seqno"

    invoke-interface {p0, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v0

    const-string v1, "cid"

    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    const-string v2, "name"

    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v2

    const-string v3, "desc"

    invoke-interface {p0, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    const/4 v4, -0x1

    if-eq v0, v4, :cond_4

    if-eq v1, v4, :cond_4

    if-eq v2, v4, :cond_4

    if-ne v3, v4, :cond_0

    goto :goto_2

    :cond_0
    new-instance v4, Ljava/util/TreeMap;

    invoke-direct {v4}, Ljava/util/TreeMap;-><init>()V

    new-instance v5, Ljava/util/TreeMap;

    invoke-direct {v5}, Ljava/util/TreeMap;-><init>()V

    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v6

    if-gez v6, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {p0, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v6

    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v7

    invoke-interface {p0, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v8

    if-lez v8, :cond_2

    const-string v8, "DESC"

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    const-string v8, "ASC"

    :goto_1
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const-string v10, "columnName"

    invoke-static {v7, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4, v9, v7}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6, v8}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    invoke-virtual {v4}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    move-result-object v0

    const-string v1, "columnsMap.values"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v5}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    move-result-object v1

    const-string v2, "ordersMap.values"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    new-instance v2, Le52;

    invoke-direct {v2, p1, p2, v0, v1}, Le52;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    return-object v2

    :cond_4
    :goto_2
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    const/4 p0, 0x0

    return-object p0

    :goto_3
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception p2

    invoke-static {p0, p1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public static final L(LXB;)LdC;
    .locals 8

    move-object v1, p0

    check-cast v1, LfC;

    const/16 p0, 0xce

    sget-object v0, LgC;->e:Lhf1;

    invoke-virtual {v1, p0, v0}, LfC;->U(ILhf1;)V

    iget-boolean p0, v1, LfC;->S:Z

    if-eqz p0, :cond_0

    iget-object p0, v1, LfC;->I:LjW1;

    invoke-static {p0}, LjW1;->z(LjW1;)V

    :cond_0
    invoke-virtual {v1}, LfC;->D()Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, LwG1;

    if-eqz v0, :cond_1

    check-cast p0, LwG1;

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    :goto_0
    if-nez p0, :cond_2

    new-instance p0, LCI1;

    new-instance v7, LcC;

    new-instance v0, LdC;

    iget-wide v2, v1, LfC;->T:J

    iget-boolean v4, v1, LfC;->q:Z

    iget-boolean v5, v1, LfC;->C:Z

    iget-object v6, v1, LfC;->h:LLC;

    iget-object v6, v6, LLC;->t:LOw2;

    invoke-direct/range {v0 .. v6}, LdC;-><init>(LfC;JZZLOw2;)V

    invoke-direct {v7, v0}, LcC;-><init>(LdC;)V

    const/4 v0, -0x1

    invoke-direct {p0, v7, v0}, LwG1;-><init>(LvG1;I)V

    invoke-virtual {v1, p0}, LfC;->k0(Ljava/lang/Object;)V

    :cond_2
    iget-object p0, p0, LwG1;->a:LvG1;

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl.CompositionContextHolder"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LcC;

    iget-object p0, p0, LcC;->a:LdC;

    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v0

    iget-object v2, p0, LdC;->f:LOl1;

    invoke-virtual {v2, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, LfC;->p(Z)V

    return-object p0
.end method

.method public static final N([Ljava/lang/Object;II)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    if-ge p1, p2, :cond_0

    const/4 v0, 0x0

    aput-object v0, p0, p1

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static O(LSg2;ZLpL0;I)LOA0;
    .locals 8

    and-int/lit8 v0, p3, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move v5, v1

    goto :goto_0

    :cond_0
    move v5, p1

    :goto_0
    and-int/lit8 p1, p3, 0x2

    if-eqz p1, :cond_1

    :goto_1
    move v4, v1

    goto :goto_2

    :cond_1
    const/4 v1, 0x1

    goto :goto_1

    :goto_2
    and-int/lit8 p1, p3, 0x4

    const/4 p3, 0x0

    if-eqz p1, :cond_2

    move-object p2, p3

    :cond_2
    if-eqz p2, :cond_3

    invoke-static {p2}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p3

    :cond_3
    move-object v6, p3

    new-instance v2, LOA0;

    const/16 v7, 0x22

    move-object v3, p0

    invoke-direct/range {v2 .. v7}, LOA0;-><init>(LSg2;ZZLjava/util/Set;I)V

    return-object v2
.end method

.method public static a(F)LMb;
    .locals 4

    new-instance v0, LMb;

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    sget-object v1, Lsh0;->b:Lnf2;

    const v2, 0x3c23d70a    # 0.01f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    const/16 v3, 0x8

    invoke-direct {v0, p0, v1, v2, v3}, LMb;-><init>(Ljava/lang/Object;Lmf2;Ljava/lang/Object;I)V

    return-object v0
.end method

.method public static final b(FF)J
    .locals 4

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v0, p0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p0, p0

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    return-wide p0
.end method

.method public static final c(Lh11;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LXB;II)V
    .locals 31

    move-object/from16 v0, p1

    move/from16 v1, p3

    move-object/from16 v2, p5

    const-string v3, "title"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onCheckedChange"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v4, p6

    check-cast v4, LfC;

    const v3, 0x3e19cb51

    invoke-virtual {v4, v3}, LfC;->a0(I)LfC;

    or-int/lit8 v3, p7, 0x6

    invoke-virtual {v4, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/16 v5, 0x20

    goto :goto_0

    :cond_0
    const/16 v5, 0x10

    :goto_0
    or-int/2addr v3, v5

    and-int/lit8 v5, p8, 0x4

    if-eqz v5, :cond_1

    or-int/lit16 v3, v3, 0x180

    move-object/from16 v6, p2

    goto :goto_2

    :cond_1
    move-object/from16 v6, p2

    invoke-virtual {v4, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    const/16 v7, 0x100

    goto :goto_1

    :cond_2
    const/16 v7, 0x80

    :goto_1
    or-int/2addr v3, v7

    :goto_2
    invoke-virtual {v4, v1}, LfC;->g(Z)Z

    move-result v7

    if-eqz v7, :cond_3

    const/16 v7, 0x800

    goto :goto_3

    :cond_3
    const/16 v7, 0x400

    :goto_3
    or-int/2addr v3, v7

    and-int/lit8 v7, p8, 0x10

    if-eqz v7, :cond_4

    or-int/lit16 v3, v3, 0x6000

    move/from16 v9, p4

    goto :goto_5

    :cond_4
    move/from16 v9, p4

    invoke-virtual {v4, v9}, LfC;->g(Z)Z

    move-result v10

    if-eqz v10, :cond_5

    const/16 v10, 0x4000

    goto :goto_4

    :cond_5
    const/16 v10, 0x2000

    :goto_4
    or-int/2addr v3, v10

    :goto_5
    invoke-virtual {v4, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_6

    const/high16 v10, 0x20000

    goto :goto_6

    :cond_6
    const/high16 v10, 0x10000

    :goto_6
    or-int/2addr v3, v10

    const v10, 0x12493

    and-int/2addr v10, v3

    const v12, 0x12492

    const/4 v14, 0x1

    if-eq v10, v12, :cond_7

    move v10, v14

    goto :goto_7

    :cond_7
    const/4 v10, 0x0

    :goto_7
    and-int/lit8 v12, v3, 0x1

    invoke-virtual {v4, v12, v10}, LfC;->O(IZ)Z

    move-result v10

    if-eqz v10, :cond_12

    if-eqz v5, :cond_8

    const/4 v5, 0x0

    move-object/from16 v22, v5

    goto :goto_8

    :cond_8
    move-object/from16 v22, v6

    :goto_8
    if-eqz v7, :cond_9

    move/from16 v16, v14

    goto :goto_9

    :cond_9
    move/from16 v16, v9

    :goto_9
    invoke-static {v4}, Lbz0;->V(LXB;)LN30;

    move-result-object v5

    sget-object v6, Le11;->a:Le11;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v6, v7}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v9

    sget-object v10, Lr30;->d:LSJ1;

    invoke-static {v9, v10}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v9

    sget-wide v11, Li30;->c:J

    const/high16 v15, 0x3e800000    # 0.25f

    invoke-static {v15, v11, v12}, Lzz;->b(FJ)J

    move-result-wide v7

    sget-object v15, LeM;->d:Lcl0;

    invoke-static {v9, v7, v8, v15}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v7

    int-to-float v8, v14

    const/high16 v9, 0x3f000000    # 0.5f

    invoke-static {v9, v11, v12}, Lzz;->b(FJ)J

    move-result-wide v11

    invoke-static {v7, v8, v11, v12, v10}, LZI;->h(Lh11;FJLAS1;)Lh11;

    move-result-object v7

    sget v8, Lv30;->e:F

    const/4 v9, 0x0

    const/4 v10, 0x2

    invoke-static {v7, v8, v9, v10}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v7

    sget-object v8, LLh;->a:LV81;

    sget v8, Lv30;->d:F

    invoke-static {v8}, LLh;->g(F)LJh;

    move-result-object v10

    sget-object v11, LyV0;->l:LCn;

    const/16 v12, 0x36

    invoke-static {v10, v11, v4, v12}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v10

    iget-wide v11, v4, LfC;->T:J

    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v11

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v12

    invoke-static {v4, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v4}, LfC;->c0()V

    iget-boolean v13, v4, LfC;->S:Z

    if-eqz v13, :cond_a

    invoke-virtual {v4, v15}, LfC;->k(Lte0;)V

    goto :goto_a

    :cond_a
    invoke-virtual {v4}, LfC;->m0()V

    :goto_a
    sget-object v13, LTB;->f:LAb;

    invoke-static {v4, v10, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v10, LTB;->e:LAb;

    invoke-static {v4, v12, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    sget-object v12, LTB;->g:LAb;

    invoke-static {v4, v11, v12}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v11, LTB;->h:Li3;

    invoke-static {v4, v11}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v9, LTB;->d:LAb;

    invoke-static {v4, v7, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 p0, v15

    const/high16 v7, 0x3f800000    # 1.0f

    float-to-double v14, v7

    const-wide/16 v18, 0x0

    cmpl-double v14, v14, v18

    if-lez v14, :cond_b

    goto :goto_b

    :cond_b
    const-string v14, "invalid weight; must be greater than zero"

    invoke-static {v14}, Lqw0;->a(Ljava/lang/String;)V

    :goto_b
    new-instance v14, LeK0;

    const/4 v15, 0x1

    invoke-direct {v14, v7, v15}, LeK0;-><init>(FZ)V

    const/4 v7, 0x0

    invoke-static {v14, v7, v8, v15}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v7

    const/high16 v8, 0x70000

    and-int/2addr v8, v3

    const/high16 v14, 0x20000

    if-ne v8, v14, :cond_c

    move v8, v15

    goto :goto_c

    :cond_c
    const/4 v8, 0x0

    :goto_c
    and-int/lit16 v14, v3, 0x1c00

    const/16 v15, 0x800

    if-ne v14, v15, :cond_d

    const/4 v14, 0x1

    goto :goto_d

    :cond_d
    const/4 v14, 0x0

    :goto_d
    or-int/2addr v8, v14

    invoke-virtual {v4}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v8, :cond_f

    sget-object v8, LWB;->a:LZ81;

    if-ne v14, v8, :cond_e

    goto :goto_e

    :cond_e
    const/4 v8, 0x0

    goto :goto_f

    :cond_f
    :goto_e
    new-instance v14, Lj30;

    const/4 v8, 0x0

    invoke-direct {v14, v2, v1, v8}, Lj30;-><init>(Lkotlin/jvm/functions/Function1;ZI)V

    invoke-virtual {v4, v14}, LfC;->j0(Ljava/lang/Object;)V

    :goto_f
    move-object/from16 v19, v14

    check-cast v19, Lte0;

    const/16 v20, 0xe

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object v15, v7

    const/16 v23, 0x1

    move-object/from16 v7, p0

    invoke-static/range {v15 .. v20}, Ls81;->r(Lh11;ZLjava/lang/String;LqJ1;Lte0;I)Lh11;

    move-result-object v14

    move/from16 v26, v16

    sget v15, Lv30;->c:F

    invoke-static {v15}, LLh;->g(F)LJh;

    move-result-object v15

    sget-object v8, LyV0;->n:LBn;

    const/4 v0, 0x6

    invoke-static {v15, v8, v4, v0}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v0

    iget-wide v1, v4, LfC;->T:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v2

    invoke-static {v4, v14}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v8

    invoke-virtual {v4}, LfC;->c0()V

    iget-boolean v14, v4, LfC;->S:Z

    if-eqz v14, :cond_10

    invoke-virtual {v4, v7}, LfC;->k(Lte0;)V

    goto :goto_10

    :cond_10
    invoke-virtual {v4}, LfC;->m0()V

    :goto_10
    invoke-static {v4, v0, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4, v2, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1, v4, v12, v4, v11}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v4, v8, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LO30;->e:LO30;

    invoke-static {v5, v0}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v17

    move v0, v3

    sget-wide v2, Li30;->g:J

    shr-int/lit8 v1, v0, 0x3

    and-int/lit8 v7, v1, 0xe

    or-int/lit16 v7, v7, 0x180

    const/16 v20, 0x0

    const/4 v8, 0x0

    const v21, 0xfffa

    move v9, v1

    const/4 v1, 0x0

    move-object/from16 v18, v4

    move-object v10, v5

    const-wide/16 v4, 0x0

    move-object v11, v6

    const/4 v6, 0x0

    move/from16 v19, v7

    move v12, v8

    const-wide/16 v7, 0x0

    move v13, v9

    const/4 v9, 0x0

    move-object v14, v10

    const/4 v10, 0x0

    move-object/from16 v16, v11

    move v15, v12

    const-wide/16 v11, 0x0

    move/from16 v24, v13

    const/4 v13, 0x0

    move-object/from16 v25, v14

    const/4 v14, 0x0

    move/from16 v27, v15

    const/4 v15, 0x0

    move-object/from16 v28, v16

    const/16 v16, 0x0

    move/from16 v27, v0

    move/from16 v30, v24

    move-object/from16 v29, v25

    move-object/from16 v0, p1

    invoke-static/range {v0 .. v21}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v4, v18

    if-eqz v22, :cond_11

    const v0, -0x422cb689

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    sget-object v0, LO30;->c:LO30;

    move-object/from16 v10, v29

    invoke-static {v10, v0}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v21

    sget-wide v6, Li30;->f:J

    shr-int/lit8 v0, v27, 0x6

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0x180

    const/16 v24, 0x0

    const v25, 0xfffa

    const/4 v5, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v23, v22

    move-object/from16 v22, v4

    move-object/from16 v4, v23

    move/from16 v23, v0

    invoke-static/range {v4 .. v25}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object v6, v4

    move-object/from16 v4, v22

    const/4 v8, 0x0

    :goto_11
    invoke-virtual {v4, v8}, LfC;->p(Z)V

    const/4 v15, 0x1

    goto :goto_12

    :cond_11
    move-object/from16 v6, v22

    const/4 v8, 0x0

    const v0, -0x4250e635

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    goto :goto_11

    :goto_12
    invoke-virtual {v4, v15}, LfC;->p(Z)V

    shr-int/lit8 v0, v27, 0x6

    and-int/lit8 v0, v0, 0x70

    shr-int/lit8 v1, v27, 0x9

    and-int/lit16 v1, v1, 0x380

    or-int/2addr v0, v1

    move/from16 v9, v30

    and-int/lit16 v1, v9, 0x1c00

    or-int v5, v0, v1

    const/4 v0, 0x0

    move/from16 v1, p3

    move-object/from16 v2, p5

    move/from16 v3, v26

    invoke-static/range {v0 .. v5}, Laz0;->a(Lh11;ZLkotlin/jvm/functions/Function1;ZLXB;I)V

    invoke-virtual {v4, v15}, LfC;->p(Z)V

    move/from16 v5, v26

    move-object/from16 v1, v28

    :goto_13
    move-object v3, v6

    goto :goto_14

    :cond_12
    invoke-virtual {v4}, LfC;->R()V

    move-object/from16 v1, p0

    move v5, v9

    goto :goto_13

    :goto_14
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v9

    if-eqz v9, :cond_13

    new-instance v0, Lk30;

    move-object/from16 v2, p1

    move/from16 v4, p3

    move-object/from16 v6, p5

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, Lk30;-><init>(Lh11;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;II)V

    iput-object v0, v9, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_13
    return-void
.end method

.method public static final d(FF)J
    .locals 4

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v0, p0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p0, p0

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    return-wide p0
.end method

.method public static final e(JLF92;Lkotlin/jvm/functions/Function2;LXB;I)V
    .locals 7

    check-cast p4, LfC;

    const v0, -0x2aaf331b

    invoke-virtual {p4, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p5, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p4, p0, p1}, LfC;->e(J)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    goto :goto_1

    :cond_1
    move v0, p5

    :goto_1
    and-int/lit8 v1, p5, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p4, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p5, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p4, p3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    if-ne v1, v2, :cond_7

    invoke-virtual {p4}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p4}, LfC;->R()V

    goto :goto_5

    :cond_7
    :goto_4
    sget-object v1, LV82;->a:LYC;

    invoke-virtual {p4, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LF92;

    invoke-virtual {v2, p2}, LF92;->d(LF92;)LF92;

    move-result-object v2

    sget-object v3, LIE;->a:LYC;

    new-instance v4, Lzz;

    invoke-direct {v4, p0, p1}, Lzz;-><init>(J)V

    invoke-virtual {v3, v4}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v3

    invoke-virtual {v1, v2}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v1

    filled-new-array {v3, v1}, [Lfv1;

    move-result-object v1

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x70

    const/16 v2, 0x8

    or-int/2addr v0, v2

    invoke-static {v1, p3, p4, v0}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_5
    invoke-virtual {p4}, LfC;->r()LND1;

    move-result-object p4

    if-eqz p4, :cond_8

    new-instance v0, Lev1;

    const/4 v6, 0x0

    move-wide v1, p0

    move-object v3, p2

    move-object v4, p3

    move v5, p5

    invoke-direct/range {v0 .. v6}, Lev1;-><init>(JLjava/lang/Object;Lkotlin/jvm/functions/Function2;II)V

    iput-object v0, p4, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_8
    return-void
.end method

.method public static f(BBBB[CI)V
    .locals 2

    invoke-static {p1}, Lrh0;->D(B)Z

    move-result v0

    if-nez v0, :cond_0

    shl-int/lit8 v0, p0, 0x1c

    add-int/lit8 v1, p1, 0x70

    add-int/2addr v1, v0

    shr-int/lit8 v0, v1, 0x1e

    if-nez v0, :cond_0

    invoke-static {p2}, Lrh0;->D(B)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p3}, Lrh0;->D(B)Z

    move-result v0

    if-nez v0, :cond_0

    and-int/lit8 p0, p0, 0x7

    shl-int/lit8 p0, p0, 0x12

    and-int/lit8 p1, p1, 0x3f

    shl-int/lit8 p1, p1, 0xc

    or-int/2addr p0, p1

    and-int/lit8 p1, p2, 0x3f

    shl-int/lit8 p1, p1, 0x6

    or-int/2addr p0, p1

    and-int/lit8 p1, p3, 0x3f

    or-int/2addr p0, p1

    ushr-int/lit8 p1, p0, 0xa

    const p2, 0xd7c0

    add-int/2addr p1, p2

    int-to-char p1, p1

    aput-char p1, p4, p5

    add-int/lit8 p5, p5, 0x1

    and-int/lit16 p0, p0, 0x3ff

    const p1, 0xdc00

    add-int/2addr p0, p1

    int-to-char p0, p0

    aput-char p0, p4, p5

    return-void

    :cond_0
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p0

    throw p0
.end method

.method public static g(BB[CI)V
    .locals 1

    const/16 v0, -0x3e

    if-lt p0, v0, :cond_0

    invoke-static {p1}, Lrh0;->D(B)Z

    move-result v0

    if-nez v0, :cond_0

    and-int/lit8 p0, p0, 0x1f

    shl-int/lit8 p0, p0, 0x6

    and-int/lit8 p1, p1, 0x3f

    or-int/2addr p0, p1

    int-to-char p0, p0

    aput-char p0, p2, p3

    return-void

    :cond_0
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p0

    throw p0
.end method

.method public static h(BBB[CI)V
    .locals 2

    invoke-static {p1}, Lrh0;->D(B)Z

    move-result v0

    if-nez v0, :cond_2

    const/16 v0, -0x20

    const/16 v1, -0x60

    if-ne p0, v0, :cond_0

    if-lt p1, v1, :cond_2

    :cond_0
    const/16 v0, -0x13

    if-ne p0, v0, :cond_1

    if-ge p1, v1, :cond_2

    :cond_1
    invoke-static {p2}, Lrh0;->D(B)Z

    move-result v0

    if-nez v0, :cond_2

    and-int/lit8 p0, p0, 0xf

    shl-int/lit8 p0, p0, 0xc

    and-int/lit8 p1, p1, 0x3f

    shl-int/lit8 p1, p1, 0x6

    or-int/2addr p0, p1

    and-int/lit8 p1, p2, 0x3f

    or-int/2addr p0, p1

    int-to-char p0, p0

    aput-char p0, p3, p4

    return-void

    :cond_2
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p0

    throw p0
.end method

.method public static final i(Lg11;)Landroid/view/View;
    .locals 1

    invoke-virtual {p0}, Lg11;->getNode()Lg11;

    move-result-object p0

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->p:LEn2;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lyb;->getInteropView()Landroid/view/View;

    move-result-object p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-eqz p0, :cond_1

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Could not fetch interop view"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final j([Ljava/lang/Object;IILH1;)Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    mul-int/lit8 v1, p2, 0x3

    add-int/lit8 v1, v1, 0x2

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "["

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p2, :cond_2

    if-lez v1, :cond_0

    const-string v2, ", "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    add-int v2, p1, v1

    aget-object v2, p0, v2

    if-ne v2, p3, :cond_1

    const-string v2, "(this Collection)"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    const-string p0, "]"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "toString(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static k(LnE;LGO0;Ljava/util/ArrayList;I)V
    .locals 40

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v10, p2

    if-nez p3, :cond_0

    iget v2, v0, LnE;->z0:I

    iget-object v3, v0, LnE;->C0:[Lfv;

    const/4 v15, 0x0

    :goto_0
    move v13, v2

    move-object v14, v3

    goto :goto_1

    :cond_0
    iget v2, v0, LnE;->A0:I

    iget-object v3, v0, LnE;->B0:[Lfv;

    const/4 v15, 0x2

    goto :goto_0

    :goto_1
    const/4 v2, 0x0

    :goto_2
    if-ge v2, v13, :cond_71

    aget-object v3, v14, v2

    iget-boolean v4, v3, Lfv;->q:Z

    iget-object v5, v3, Lfv;->a:LmE;

    const/4 v6, 0x3

    const/16 v16, 0x0

    const/16 v7, 0x8

    if-nez v4, :cond_19

    iget v4, v3, Lfv;->l:I

    mul-int/lit8 v17, v4, 0x2

    move-object v8, v5

    move-object v12, v8

    const/16 v18, 0x0

    const/16 v19, 0x0

    :goto_3
    if-nez v18, :cond_14

    const/16 v21, 0x1

    iget v9, v3, Lfv;->i:I

    add-int/lit8 v9, v9, 0x1

    iput v9, v3, Lfv;->i:I

    iget-object v9, v8, LmE;->m0:[LmE;

    iget-object v11, v8, LmE;->Q:[LRD;

    aput-object v16, v9, v4

    iget-object v9, v8, LmE;->l0:[LmE;

    aput-object v16, v9, v4

    iget v9, v8, LmE;->g0:I

    if-eq v9, v7, :cond_e

    invoke-virtual {v8, v4}, LmE;->j(I)I

    aget-object v9, v11, v17

    invoke-virtual {v9}, LRD;->e()I

    add-int/lit8 v9, v17, 0x1

    aget-object v23, v11, v9

    invoke-virtual/range {v23 .. v23}, LRD;->e()I

    aget-object v23, v11, v17

    invoke-virtual/range {v23 .. v23}, LRD;->e()I

    aget-object v9, v11, v9

    invoke-virtual {v9}, LRD;->e()I

    iget-object v9, v3, Lfv;->b:LmE;

    if-nez v9, :cond_1

    iput-object v8, v3, Lfv;->b:LmE;

    :cond_1
    iput-object v8, v3, Lfv;->d:LmE;

    iget-object v9, v8, LmE;->p0:[I

    aget v9, v9, v4

    if-ne v9, v6, :cond_e

    iget-object v7, v8, LmE;->t:[I

    aget v7, v7, v4

    if-eqz v7, :cond_3

    if-eq v7, v6, :cond_3

    const/4 v6, 0x2

    if-ne v7, v6, :cond_2

    goto :goto_4

    :cond_2
    move/from16 v25, v2

    move/from16 v26, v4

    goto :goto_7

    :cond_3
    :goto_4
    iget v6, v3, Lfv;->j:I

    add-int/lit8 v6, v6, 0x1

    iput v6, v3, Lfv;->j:I

    iget-object v6, v8, LmE;->k0:[F

    aget v6, v6, v4

    cmpl-float v25, v6, v19

    if-lez v25, :cond_4

    move/from16 v25, v2

    iget v2, v3, Lfv;->k:F

    add-float/2addr v2, v6

    iput v2, v3, Lfv;->k:F

    goto :goto_5

    :cond_4
    move/from16 v25, v2

    :goto_5
    iget v2, v8, LmE;->g0:I

    move/from16 v26, v4

    const/16 v4, 0x8

    if-eq v2, v4, :cond_8

    const/4 v2, 0x3

    if-ne v9, v2, :cond_8

    if-eqz v7, :cond_5

    if-ne v7, v2, :cond_8

    :cond_5
    cmpg-float v2, v6, v19

    if-gez v2, :cond_6

    move/from16 v2, v21

    iput-boolean v2, v3, Lfv;->n:Z

    goto :goto_6

    :cond_6
    move/from16 v2, v21

    iput-boolean v2, v3, Lfv;->o:Z

    :goto_6
    iget-object v2, v3, Lfv;->h:Ljava/util/ArrayList;

    if-nez v2, :cond_7

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, v3, Lfv;->h:Ljava/util/ArrayList;

    :cond_7
    iget-object v2, v3, Lfv;->h:Ljava/util/ArrayList;

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_8
    iget-object v2, v3, Lfv;->f:LmE;

    if-nez v2, :cond_9

    iput-object v8, v3, Lfv;->f:LmE;

    :cond_9
    iget-object v2, v3, Lfv;->g:LmE;

    if-eqz v2, :cond_a

    iget-object v2, v2, LmE;->l0:[LmE;

    aput-object v8, v2, v26

    :cond_a
    iput-object v8, v3, Lfv;->g:LmE;

    :goto_7
    if-nez v26, :cond_c

    iget v2, v8, LmE;->r:I

    if-eqz v2, :cond_b

    goto :goto_8

    :cond_b
    iget v2, v8, LmE;->u:I

    if-nez v2, :cond_f

    iget v2, v8, LmE;->v:I

    goto :goto_8

    :cond_c
    iget v2, v8, LmE;->s:I

    if-eqz v2, :cond_d

    goto :goto_8

    :cond_d
    iget v2, v8, LmE;->x:I

    if-nez v2, :cond_f

    iget v2, v8, LmE;->y:I

    goto :goto_8

    :cond_e
    move/from16 v25, v2

    move/from16 v26, v4

    :cond_f
    :goto_8
    if-eq v12, v8, :cond_10

    iget-object v2, v12, LmE;->m0:[LmE;

    aput-object v8, v2, v26

    :cond_10
    add-int/lit8 v2, v17, 0x1

    aget-object v2, v11, v2

    iget-object v2, v2, LRD;->f:LRD;

    if-eqz v2, :cond_11

    iget-object v2, v2, LRD;->d:LmE;

    iget-object v4, v2, LmE;->Q:[LRD;

    aget-object v4, v4, v17

    iget-object v4, v4, LRD;->f:LRD;

    if-eqz v4, :cond_11

    iget-object v4, v4, LRD;->d:LmE;

    if-eq v4, v8, :cond_12

    :cond_11
    move-object/from16 v2, v16

    :cond_12
    if-eqz v2, :cond_13

    goto :goto_9

    :cond_13
    move-object v2, v8

    const/16 v18, 0x1

    :goto_9
    move-object v12, v8

    move/from16 v4, v26

    const/4 v6, 0x3

    const/16 v7, 0x8

    move-object v8, v2

    move/from16 v2, v25

    goto/16 :goto_3

    :cond_14
    move/from16 v25, v2

    move/from16 v26, v4

    iget-object v2, v3, Lfv;->b:LmE;

    if-eqz v2, :cond_15

    iget-object v2, v2, LmE;->Q:[LRD;

    aget-object v2, v2, v17

    invoke-virtual {v2}, LRD;->e()I

    :cond_15
    iget-object v2, v3, Lfv;->d:LmE;

    if-eqz v2, :cond_16

    iget-object v2, v2, LmE;->Q:[LRD;

    add-int/lit8 v17, v17, 0x1

    aget-object v2, v2, v17

    invoke-virtual {v2}, LRD;->e()I

    :cond_16
    iput-object v8, v3, Lfv;->c:LmE;

    if-nez v26, :cond_17

    iget-boolean v2, v3, Lfv;->m:Z

    if-eqz v2, :cond_17

    iput-object v8, v3, Lfv;->e:LmE;

    goto :goto_a

    :cond_17
    iput-object v5, v3, Lfv;->e:LmE;

    :goto_a
    iget-boolean v2, v3, Lfv;->o:Z

    if-eqz v2, :cond_18

    iget-boolean v2, v3, Lfv;->n:Z

    if-eqz v2, :cond_18

    const/4 v2, 0x1

    goto :goto_b

    :cond_18
    const/4 v2, 0x0

    :goto_b
    iput-boolean v2, v3, Lfv;->p:Z

    :goto_c
    const/4 v2, 0x1

    goto :goto_d

    :cond_19
    move/from16 v25, v2

    const/16 v19, 0x0

    goto :goto_c

    :goto_d
    iput-boolean v2, v3, Lfv;->q:Z

    if-eqz v10, :cond_1b

    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1a

    goto :goto_e

    :cond_1a
    move/from16 v37, v13

    move-object/from16 v19, v14

    const/16 v20, 0x0

    const/16 v27, 0x2

    goto/16 :goto_48

    :cond_1b
    :goto_e
    iget-object v11, v3, Lfv;->c:LmE;

    iget-object v12, v3, Lfv;->b:LmE;

    iget-object v2, v3, Lfv;->d:LmE;

    iget-object v4, v3, Lfv;->e:LmE;

    iget v6, v3, Lfv;->k:F

    iget-object v7, v0, LmE;->p0:[I

    iget-object v8, v0, LmE;->Q:[LRD;

    aget v7, v7, p3

    const/4 v9, 0x2

    if-ne v7, v9, :cond_1c

    const/4 v7, 0x1

    goto :goto_f

    :cond_1c
    const/4 v7, 0x0

    :goto_f
    if-nez p3, :cond_20

    iget v9, v4, LmE;->i0:I

    if-nez v9, :cond_1d

    const/16 v21, 0x1

    :goto_10
    move/from16 v17, v6

    const/4 v6, 0x1

    goto :goto_11

    :cond_1d
    const/16 v21, 0x0

    goto :goto_10

    :goto_11
    if-ne v9, v6, :cond_1e

    move/from16 v18, v6

    :goto_12
    const/4 v6, 0x2

    goto :goto_13

    :cond_1e
    const/16 v18, 0x0

    goto :goto_12

    :goto_13
    if-ne v9, v6, :cond_1f

    const/4 v9, 0x1

    goto :goto_14

    :cond_1f
    const/4 v9, 0x0

    :goto_14
    move-object v6, v5

    move/from16 v28, v7

    move/from16 v26, v21

    :goto_15
    const/16 v22, 0x0

    goto :goto_1b

    :cond_20
    move/from16 v17, v6

    move v6, v9

    iget v9, v4, LmE;->j0:I

    if-nez v9, :cond_21

    const/16 v22, 0x1

    :goto_16
    const/4 v6, 0x1

    goto :goto_17

    :cond_21
    const/16 v22, 0x0

    goto :goto_16

    :goto_17
    if-ne v9, v6, :cond_22

    const/16 v18, 0x1

    :goto_18
    const/4 v6, 0x2

    goto :goto_19

    :cond_22
    const/16 v18, 0x0

    goto :goto_18

    :goto_19
    if-ne v9, v6, :cond_23

    const/4 v9, 0x1

    goto :goto_1a

    :cond_23
    const/4 v9, 0x0

    :goto_1a
    move-object v6, v5

    move/from16 v28, v7

    move/from16 v26, v22

    goto :goto_15

    :goto_1b
    if-nez v22, :cond_31

    iget-object v7, v6, LmE;->Q:[LRD;

    move-object/from16 v32, v7

    iget-object v7, v6, LmE;->p0:[I

    move-object/from16 v33, v7

    aget-object v7, v32, v15

    if-eqz v9, :cond_24

    const/16 v30, 0x1

    goto :goto_1c

    :cond_24
    const/16 v30, 0x4

    :goto_1c
    invoke-virtual {v7}, LRD;->e()I

    move-result v34

    move-object/from16 v35, v8

    aget v8, v33, p3

    move/from16 v36, v9

    const/4 v9, 0x3

    if-ne v8, v9, :cond_25

    iget-object v8, v6, LmE;->t:[I

    aget v8, v8, p3

    if-nez v8, :cond_25

    const/4 v8, 0x1

    goto :goto_1d

    :cond_25
    const/4 v8, 0x0

    :goto_1d
    iget-object v9, v7, LRD;->f:LRD;

    if-eqz v9, :cond_26

    if-eq v6, v5, :cond_26

    invoke-virtual {v9}, LRD;->e()I

    move-result v9

    add-int v34, v9, v34

    :cond_26
    move/from16 v9, v34

    if-eqz v36, :cond_27

    if-eq v6, v5, :cond_27

    if-eq v6, v12, :cond_27

    const/16 v30, 0x8

    :cond_27
    move/from16 v34, v8

    iget-object v8, v7, LRD;->f:LRD;

    if-eqz v8, :cond_2b

    if-ne v6, v12, :cond_28

    iget-object v10, v7, LRD;->i:LCX1;

    iget-object v8, v8, LRD;->i:LCX1;

    move/from16 v37, v13

    const/4 v13, 0x6

    invoke-virtual {v1, v10, v8, v9, v13}, LGO0;->f(LCX1;LCX1;II)V

    goto :goto_1e

    :cond_28
    move/from16 v37, v13

    iget-object v10, v7, LRD;->i:LCX1;

    iget-object v8, v8, LRD;->i:LCX1;

    const/16 v13, 0x8

    invoke-virtual {v1, v10, v8, v9, v13}, LGO0;->f(LCX1;LCX1;II)V

    :goto_1e
    if-eqz v34, :cond_29

    if-nez v36, :cond_29

    const/16 v30, 0x5

    :cond_29
    if-ne v6, v12, :cond_2a

    if-eqz v36, :cond_2a

    iget-object v8, v6, LmE;->S:[Z

    aget-boolean v8, v8, p3

    if-eqz v8, :cond_2a

    const/4 v8, 0x5

    goto :goto_1f

    :cond_2a
    move/from16 v8, v30

    :goto_1f
    iget-object v10, v7, LRD;->i:LCX1;

    iget-object v7, v7, LRD;->f:LRD;

    iget-object v7, v7, LRD;->i:LCX1;

    invoke-virtual {v1, v10, v7, v9, v8}, LGO0;->e(LCX1;LCX1;II)V

    goto :goto_20

    :cond_2b
    move/from16 v37, v13

    :goto_20
    if-eqz v28, :cond_2d

    iget v7, v6, LmE;->g0:I

    const/16 v13, 0x8

    if-eq v7, v13, :cond_2c

    aget v7, v33, p3

    const/4 v9, 0x3

    if-ne v7, v9, :cond_2c

    add-int/lit8 v7, v15, 0x1

    aget-object v7, v32, v7

    iget-object v7, v7, LRD;->i:LCX1;

    aget-object v8, v32, v15

    iget-object v8, v8, LRD;->i:LCX1;

    const/4 v9, 0x0

    const/4 v10, 0x5

    invoke-virtual {v1, v7, v8, v9, v10}, LGO0;->f(LCX1;LCX1;II)V

    goto :goto_21

    :cond_2c
    const/4 v9, 0x0

    :goto_21
    aget-object v7, v32, v15

    iget-object v7, v7, LRD;->i:LCX1;

    aget-object v8, v35, v15

    iget-object v8, v8, LRD;->i:LCX1;

    const/16 v13, 0x8

    invoke-virtual {v1, v7, v8, v9, v13}, LGO0;->f(LCX1;LCX1;II)V

    :cond_2d
    add-int/lit8 v7, v15, 0x1

    aget-object v7, v32, v7

    iget-object v7, v7, LRD;->f:LRD;

    if-eqz v7, :cond_2e

    iget-object v7, v7, LRD;->d:LmE;

    iget-object v8, v7, LmE;->Q:[LRD;

    aget-object v8, v8, v15

    iget-object v8, v8, LRD;->f:LRD;

    if-eqz v8, :cond_2e

    iget-object v8, v8, LRD;->d:LmE;

    if-eq v8, v6, :cond_2f

    :cond_2e
    move-object/from16 v7, v16

    :cond_2f
    if-eqz v7, :cond_30

    move-object v6, v7

    goto :goto_22

    :cond_30
    const/16 v22, 0x1

    :goto_22
    move-object/from16 v10, p2

    move-object/from16 v8, v35

    move/from16 v9, v36

    move/from16 v13, v37

    goto/16 :goto_1b

    :cond_31
    move-object/from16 v35, v8

    move/from16 v36, v9

    move/from16 v37, v13

    if-eqz v2, :cond_34

    iget-object v6, v11, LmE;->Q:[LRD;

    add-int/lit8 v7, v15, 0x1

    aget-object v6, v6, v7

    iget-object v6, v6, LRD;->f:LRD;

    if-eqz v6, :cond_34

    iget-object v6, v2, LmE;->Q:[LRD;

    aget-object v6, v6, v7

    iget-object v8, v2, LmE;->p0:[I

    aget v8, v8, p3

    const/4 v9, 0x3

    if-ne v8, v9, :cond_32

    iget-object v8, v2, LmE;->t:[I

    aget v8, v8, p3

    if-nez v8, :cond_32

    if-nez v36, :cond_32

    iget-object v8, v6, LRD;->f:LRD;

    iget-object v9, v8, LRD;->d:LmE;

    if-ne v9, v0, :cond_32

    iget-object v9, v6, LRD;->i:LCX1;

    iget-object v8, v8, LRD;->i:LCX1;

    invoke-virtual {v6}, LRD;->e()I

    move-result v10

    neg-int v10, v10

    const/4 v13, 0x5

    invoke-virtual {v1, v9, v8, v10, v13}, LGO0;->e(LCX1;LCX1;II)V

    goto :goto_23

    :cond_32
    const/4 v13, 0x5

    if-eqz v36, :cond_33

    iget-object v8, v6, LRD;->f:LRD;

    iget-object v9, v8, LRD;->d:LmE;

    if-ne v9, v0, :cond_33

    iget-object v9, v6, LRD;->i:LCX1;

    iget-object v8, v8, LRD;->i:LCX1;

    invoke-virtual {v6}, LRD;->e()I

    move-result v10

    neg-int v10, v10

    const/4 v13, 0x4

    invoke-virtual {v1, v9, v8, v10, v13}, LGO0;->e(LCX1;LCX1;II)V

    :cond_33
    :goto_23
    iget-object v8, v6, LRD;->i:LCX1;

    iget-object v9, v11, LmE;->Q:[LRD;

    aget-object v7, v9, v7

    iget-object v7, v7, LRD;->f:LRD;

    iget-object v7, v7, LRD;->i:LCX1;

    invoke-virtual {v6}, LRD;->e()I

    move-result v6

    neg-int v6, v6

    const/4 v13, 0x6

    invoke-virtual {v1, v8, v7, v6, v13}, LGO0;->g(LCX1;LCX1;II)V

    :cond_34
    if-eqz v28, :cond_35

    add-int/lit8 v6, v15, 0x1

    aget-object v7, v35, v6

    iget-object v7, v7, LRD;->i:LCX1;

    iget-object v8, v11, LmE;->Q:[LRD;

    aget-object v6, v8, v6

    iget-object v8, v6, LRD;->i:LCX1;

    invoke-virtual {v6}, LRD;->e()I

    move-result v6

    const/16 v13, 0x8

    invoke-virtual {v1, v7, v8, v6, v13}, LGO0;->f(LCX1;LCX1;II)V

    :cond_35
    iget-object v6, v3, Lfv;->h:Ljava/util/ArrayList;

    if-eqz v6, :cond_3f

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v8, 0x1

    if-le v7, v8, :cond_3f

    iget-boolean v9, v3, Lfv;->n:Z

    if-eqz v9, :cond_36

    iget-boolean v9, v3, Lfv;->p:Z

    if-nez v9, :cond_36

    iget v9, v3, Lfv;->j:I

    int-to-float v9, v9

    move/from16 v17, v9

    :cond_36
    move-object/from16 v10, v16

    move/from16 v13, v19

    const/4 v9, 0x0

    :goto_24
    if-ge v9, v7, :cond_3f

    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v21

    move-object/from16 v8, v21

    check-cast v8, LmE;

    iget-object v0, v8, LmE;->k0:[F

    move-object/from16 v21, v0

    iget-object v0, v8, LmE;->Q:[LRD;

    aget v21, v21, p3

    cmpg-float v24, v21, v19

    move-object/from16 v28, v0

    if-gez v24, :cond_38

    iget-boolean v0, v3, Lfv;->p:Z

    if-eqz v0, :cond_37

    add-int/lit8 v0, v15, 0x1

    aget-object v0, v28, v0

    iget-object v0, v0, LRD;->i:LCX1;

    aget-object v8, v28, v15

    iget-object v8, v8, LRD;->i:LCX1;

    move-object/from16 v29, v6

    move/from16 v30, v7

    const/4 v6, 0x0

    const/4 v7, 0x4

    invoke-virtual {v1, v0, v8, v6, v7}, LGO0;->e(LCX1;LCX1;II)V

    move/from16 v20, v9

    move v9, v6

    goto :goto_25

    :cond_37
    const/high16 v21, 0x3f800000    # 1.0f

    :cond_38
    move-object/from16 v29, v6

    move/from16 v30, v7

    const/4 v7, 0x4

    cmpl-float v0, v21, v19

    if-nez v0, :cond_39

    add-int/lit8 v0, v15, 0x1

    aget-object v0, v28, v0

    iget-object v0, v0, LRD;->i:LCX1;

    aget-object v6, v28, v15

    iget-object v6, v6, LRD;->i:LCX1;

    move/from16 v20, v9

    const/16 v8, 0x8

    const/4 v9, 0x0

    invoke-virtual {v1, v0, v6, v9, v8}, LGO0;->e(LCX1;LCX1;II)V

    :goto_25
    move/from16 v35, v19

    move-object/from16 v19, v14

    goto/16 :goto_2a

    :cond_39
    move/from16 v20, v9

    const/4 v9, 0x0

    if-eqz v10, :cond_3e

    iget-object v6, v10, LmE;->Q:[LRD;

    aget-object v10, v6, v15

    iget-object v10, v10, LRD;->i:LCX1;

    add-int/lit8 v32, v15, 0x1

    aget-object v6, v6, v32

    iget-object v6, v6, LRD;->i:LCX1;

    aget-object v7, v28, v15

    iget-object v7, v7, LRD;->i:LCX1;

    aget-object v9, v28, v32

    iget-object v9, v9, LRD;->i:LCX1;

    move/from16 v28, v0

    invoke-virtual {v1}, LGO0;->l()Lfi;

    move-result-object v0

    move-object/from16 v32, v8

    move/from16 v8, v19

    iput v8, v0, Lfi;->b:F

    cmpl-float v19, v17, v8

    move/from16 v35, v8

    const/high16 v8, -0x40800000    # -1.0f

    if-eqz v19, :cond_3a

    cmpl-float v19, v13, v21

    if-nez v19, :cond_3b

    :cond_3a
    move-object/from16 v19, v14

    move v14, v8

    const/high16 v8, 0x3f800000    # 1.0f

    goto :goto_27

    :cond_3b
    cmpl-float v19, v13, v35

    if-nez v19, :cond_3c

    iget-object v7, v0, Lfi;->d:LTh;

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual {v7, v10, v9}, LTh;->g(LCX1;F)V

    iget-object v7, v0, Lfi;->d:LTh;

    invoke-virtual {v7, v6, v8}, LTh;->g(LCX1;F)V

    :goto_26
    move-object/from16 v19, v14

    goto :goto_28

    :cond_3c
    const/high16 v8, 0x3f800000    # 1.0f

    if-nez v28, :cond_3d

    iget-object v6, v0, Lfi;->d:LTh;

    invoke-virtual {v6, v7, v8}, LTh;->g(LCX1;F)V

    iget-object v6, v0, Lfi;->d:LTh;

    const/high16 v7, -0x40800000    # -1.0f

    invoke-virtual {v6, v9, v7}, LTh;->g(LCX1;F)V

    goto :goto_26

    :cond_3d
    div-float v13, v13, v17

    div-float v19, v21, v17

    div-float v13, v13, v19

    move-object/from16 v19, v14

    iget-object v14, v0, Lfi;->d:LTh;

    invoke-virtual {v14, v10, v8}, LTh;->g(LCX1;F)V

    iget-object v8, v0, Lfi;->d:LTh;

    const/high16 v14, -0x40800000    # -1.0f

    invoke-virtual {v8, v6, v14}, LTh;->g(LCX1;F)V

    iget-object v6, v0, Lfi;->d:LTh;

    invoke-virtual {v6, v9, v13}, LTh;->g(LCX1;F)V

    iget-object v6, v0, Lfi;->d:LTh;

    neg-float v8, v13

    invoke-virtual {v6, v7, v8}, LTh;->g(LCX1;F)V

    goto :goto_28

    :goto_27
    iget-object v13, v0, Lfi;->d:LTh;

    invoke-virtual {v13, v10, v8}, LTh;->g(LCX1;F)V

    iget-object v10, v0, Lfi;->d:LTh;

    invoke-virtual {v10, v6, v14}, LTh;->g(LCX1;F)V

    iget-object v6, v0, Lfi;->d:LTh;

    invoke-virtual {v6, v9, v8}, LTh;->g(LCX1;F)V

    iget-object v6, v0, Lfi;->d:LTh;

    invoke-virtual {v6, v7, v14}, LTh;->g(LCX1;F)V

    :goto_28
    invoke-virtual {v1, v0}, LGO0;->c(Lfi;)V

    goto :goto_29

    :cond_3e
    move-object/from16 v32, v8

    move/from16 v35, v19

    move-object/from16 v19, v14

    :goto_29
    move/from16 v13, v21

    move-object/from16 v10, v32

    :goto_2a
    add-int/lit8 v9, v20, 0x1

    const/4 v8, 0x1

    move-object/from16 v0, p0

    move-object/from16 v14, v19

    move-object/from16 v6, v29

    move/from16 v7, v30

    move/from16 v19, v35

    goto/16 :goto_24

    :cond_3f
    move-object/from16 v19, v14

    if-eqz v12, :cond_40

    if-eq v12, v2, :cond_41

    if-eqz v36, :cond_40

    goto :goto_2b

    :cond_40
    move-object v0, v2

    const/16 v20, 0x0

    const/16 v27, 0x2

    goto :goto_31

    :cond_41
    :goto_2b
    iget-object v0, v5, LmE;->Q:[LRD;

    aget-object v0, v0, v15

    iget-object v3, v11, LmE;->Q:[LRD;

    add-int/lit8 v5, v15, 0x1

    aget-object v3, v3, v5

    iget-object v0, v0, LRD;->f:LRD;

    if-eqz v0, :cond_42

    iget-object v0, v0, LRD;->i:LCX1;

    goto :goto_2c

    :cond_42
    move-object/from16 v0, v16

    :goto_2c
    iget-object v6, v3, LRD;->f:LRD;

    if-eqz v6, :cond_43

    iget-object v6, v6, LRD;->i:LCX1;

    goto :goto_2d

    :cond_43
    move-object/from16 v6, v16

    :goto_2d
    iget-object v7, v12, LmE;->Q:[LRD;

    aget-object v7, v7, v15

    if-eqz v2, :cond_44

    iget-object v3, v2, LmE;->Q:[LRD;

    aget-object v3, v3, v5

    :cond_44
    if-eqz v0, :cond_46

    if-eqz v6, :cond_46

    if-nez p3, :cond_45

    iget v4, v4, LmE;->d0:F

    :goto_2e
    move v5, v4

    goto :goto_2f

    :cond_45
    iget v4, v4, LmE;->e0:F

    goto :goto_2e

    :goto_2f
    invoke-virtual {v7}, LRD;->e()I

    move-result v4

    invoke-virtual {v3}, LRD;->e()I

    move-result v8

    iget-object v7, v7, LRD;->i:LCX1;

    iget-object v3, v3, LRD;->i:LCX1;

    const/4 v9, 0x7

    move-object/from16 v20, v3

    move-object v3, v0

    move-object v0, v2

    move-object v2, v7

    move-object/from16 v7, v20

    const/16 v20, 0x0

    const/16 v27, 0x2

    invoke-virtual/range {v1 .. v9}, LGO0;->b(LCX1;LCX1;IFLCX1;LCX1;II)V

    goto :goto_30

    :cond_46
    move-object v0, v2

    const/16 v20, 0x0

    const/16 v27, 0x2

    :cond_47
    :goto_30
    move-object/from16 v1, p1

    goto/16 :goto_45

    :goto_31
    if-eqz v26, :cond_59

    if-eqz v12, :cond_59

    iget v1, v3, Lfv;->j:I

    if-lez v1, :cond_48

    iget v2, v3, Lfv;->i:I

    if-ne v2, v1, :cond_48

    const/16 v22, 0x1

    goto :goto_32

    :cond_48
    move/from16 v22, v20

    :goto_32
    move-object v10, v12

    move-object v13, v10

    :goto_33
    if-eqz v10, :cond_47

    iget-object v1, v10, LmE;->Q:[LRD;

    iget-object v2, v10, LmE;->m0:[LmE;

    aget-object v2, v2, p3

    move-object v14, v2

    :goto_34
    if-eqz v14, :cond_49

    iget v2, v14, LmE;->g0:I

    const/16 v4, 0x8

    if-ne v2, v4, :cond_4a

    iget-object v2, v14, LmE;->m0:[LmE;

    aget-object v14, v2, p3

    goto :goto_34

    :cond_49
    const/16 v4, 0x8

    :cond_4a
    if-nez v14, :cond_4c

    if-ne v10, v0, :cond_4b

    goto :goto_35

    :cond_4b
    move-object/from16 v38, v5

    move-object/from16 v17, v13

    const/16 v31, 0x5

    move v13, v4

    goto/16 :goto_3b

    :cond_4c
    :goto_35
    aget-object v2, v1, v15

    iget-object v3, v2, LRD;->i:LCX1;

    iget-object v6, v2, LRD;->f:LRD;

    if-eqz v6, :cond_4d

    iget-object v6, v6, LRD;->i:LCX1;

    goto :goto_36

    :cond_4d
    move-object/from16 v6, v16

    :goto_36
    if-eq v13, v10, :cond_4e

    iget-object v6, v13, LmE;->Q:[LRD;

    add-int/lit8 v7, v15, 0x1

    aget-object v6, v6, v7

    iget-object v6, v6, LRD;->i:LCX1;

    goto :goto_37

    :cond_4e
    if-ne v10, v12, :cond_50

    iget-object v6, v5, LmE;->Q:[LRD;

    aget-object v6, v6, v15

    iget-object v6, v6, LRD;->f:LRD;

    if-eqz v6, :cond_4f

    iget-object v6, v6, LRD;->i:LCX1;

    goto :goto_37

    :cond_4f
    move-object/from16 v6, v16

    :cond_50
    :goto_37
    invoke-virtual {v2}, LRD;->e()I

    move-result v2

    add-int/lit8 v7, v15, 0x1

    aget-object v8, v1, v7

    invoke-virtual {v8}, LRD;->e()I

    move-result v8

    if-eqz v14, :cond_51

    iget-object v9, v14, LmE;->Q:[LRD;

    aget-object v9, v9, v15

    iget-object v4, v9, LRD;->i:LCX1;

    goto :goto_38

    :cond_51
    iget-object v4, v11, LmE;->Q:[LRD;

    aget-object v4, v4, v7

    iget-object v9, v4, LRD;->f:LRD;

    if-eqz v9, :cond_52

    iget-object v4, v9, LRD;->i:LCX1;

    goto :goto_38

    :cond_52
    move-object/from16 v4, v16

    :goto_38
    aget-object v1, v1, v7

    iget-object v1, v1, LRD;->i:LCX1;

    if-eqz v9, :cond_53

    invoke-virtual {v9}, LRD;->e()I

    move-result v9

    add-int/2addr v8, v9

    :cond_53
    iget-object v9, v13, LmE;->Q:[LRD;

    aget-object v9, v9, v7

    invoke-virtual {v9}, LRD;->e()I

    move-result v9

    add-int/2addr v9, v2

    if-eqz v3, :cond_57

    if-eqz v6, :cond_57

    if-eqz v4, :cond_57

    if-eqz v1, :cond_57

    if-ne v10, v12, :cond_54

    iget-object v2, v12, LmE;->Q:[LRD;

    aget-object v2, v2, v15

    invoke-virtual {v2}, LRD;->e()I

    move-result v9

    :cond_54
    if-ne v10, v0, :cond_55

    iget-object v2, v0, LmE;->Q:[LRD;

    aget-object v2, v2, v7

    invoke-virtual {v2}, LRD;->e()I

    move-result v8

    :cond_55
    move-object v2, v3

    move-object v3, v6

    move-object v6, v4

    move v4, v9

    if-eqz v22, :cond_56

    const/16 v9, 0x8

    :goto_39
    move-object v7, v5

    goto :goto_3a

    :cond_56
    const/4 v9, 0x5

    goto :goto_39

    :goto_3a
    const/high16 v5, 0x3f000000    # 0.5f

    move-object/from16 v38, v7

    move-object/from16 v17, v13

    const/16 v13, 0x8

    const/16 v31, 0x5

    move-object v7, v1

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v9}, LGO0;->b(LCX1;LCX1;IFLCX1;LCX1;II)V

    goto :goto_3b

    :cond_57
    move-object/from16 v38, v5

    move-object/from16 v17, v13

    const/16 v13, 0x8

    const/16 v31, 0x5

    :goto_3b
    iget v1, v10, LmE;->g0:I

    if-eq v1, v13, :cond_58

    move-object/from16 v17, v10

    :cond_58
    move-object v10, v14

    move-object/from16 v13, v17

    move-object/from16 v5, v38

    goto/16 :goto_33

    :cond_59
    move-object/from16 v38, v5

    const/16 v13, 0x8

    if-eqz v18, :cond_47

    if-eqz v12, :cond_47

    iget v1, v3, Lfv;->j:I

    if-lez v1, :cond_5a

    iget v2, v3, Lfv;->i:I

    if-ne v2, v1, :cond_5a

    const/16 v22, 0x1

    goto :goto_3c

    :cond_5a
    move/from16 v22, v20

    :goto_3c
    move-object v10, v12

    move-object v14, v10

    :goto_3d
    if-eqz v10, :cond_65

    iget-object v1, v10, LmE;->Q:[LRD;

    iget-object v2, v10, LmE;->m0:[LmE;

    aget-object v2, v2, p3

    :goto_3e
    if-eqz v2, :cond_5b

    iget v3, v2, LmE;->g0:I

    if-ne v3, v13, :cond_5b

    iget-object v2, v2, LmE;->m0:[LmE;

    aget-object v2, v2, p3

    goto :goto_3e

    :cond_5b
    if-eq v10, v12, :cond_63

    if-eq v10, v0, :cond_63

    if-eqz v2, :cond_63

    if-ne v2, v0, :cond_5c

    move-object/from16 v2, v16

    :cond_5c
    aget-object v3, v1, v15

    iget-object v4, v3, LRD;->i:LCX1;

    iget-object v5, v14, LmE;->Q:[LRD;

    add-int/lit8 v6, v15, 0x1

    aget-object v5, v5, v6

    iget-object v5, v5, LRD;->i:LCX1;

    invoke-virtual {v3}, LRD;->e()I

    move-result v3

    aget-object v7, v1, v6

    invoke-virtual {v7}, LRD;->e()I

    move-result v7

    if-eqz v2, :cond_5e

    iget-object v1, v2, LmE;->Q:[LRD;

    aget-object v1, v1, v15

    iget-object v8, v1, LRD;->i:LCX1;

    iget-object v9, v1, LRD;->f:LRD;

    if-eqz v9, :cond_5d

    iget-object v9, v9, LRD;->i:LCX1;

    goto :goto_40

    :cond_5d
    move-object/from16 v9, v16

    goto :goto_40

    :cond_5e
    iget-object v8, v0, LmE;->Q:[LRD;

    aget-object v8, v8, v15

    if-eqz v8, :cond_5f

    iget-object v9, v8, LRD;->i:LCX1;

    goto :goto_3f

    :cond_5f
    move-object/from16 v9, v16

    :goto_3f
    aget-object v1, v1, v6

    iget-object v1, v1, LRD;->i:LCX1;

    move-object/from16 v39, v9

    move-object v9, v1

    move-object v1, v8

    move-object/from16 v8, v39

    :goto_40
    if-eqz v1, :cond_60

    invoke-virtual {v1}, LRD;->e()I

    move-result v1

    add-int/2addr v7, v1

    :cond_60
    iget-object v1, v14, LmE;->Q:[LRD;

    aget-object v1, v1, v6

    invoke-virtual {v1}, LRD;->e()I

    move-result v1

    add-int/2addr v1, v3

    move-object v6, v8

    move v8, v7

    move-object v7, v9

    if-eqz v22, :cond_61

    move v9, v13

    goto :goto_41

    :cond_61
    const/4 v9, 0x4

    :goto_41
    if-eqz v4, :cond_62

    if-eqz v5, :cond_62

    if-eqz v6, :cond_62

    if-eqz v7, :cond_62

    move-object v3, v5

    const/high16 v5, 0x3f000000    # 0.5f

    move-object/from16 v17, v2

    move-object v2, v4

    const/16 v30, 0x4

    move v4, v1

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v9}, LGO0;->b(LCX1;LCX1;IFLCX1;LCX1;II)V

    goto :goto_42

    :cond_62
    move-object/from16 v1, p1

    move-object/from16 v17, v2

    const/16 v30, 0x4

    :goto_42
    move-object/from16 v2, v17

    goto :goto_43

    :cond_63
    move-object/from16 v1, p1

    const/16 v30, 0x4

    :goto_43
    iget v3, v10, LmE;->g0:I

    if-eq v3, v13, :cond_64

    move-object v14, v10

    :cond_64
    move-object v10, v2

    goto/16 :goto_3d

    :cond_65
    move-object/from16 v1, p1

    iget-object v2, v12, LmE;->Q:[LRD;

    aget-object v2, v2, v15

    move-object/from16 v7, v38

    iget-object v3, v7, LmE;->Q:[LRD;

    aget-object v3, v3, v15

    iget-object v3, v3, LRD;->f:LRD;

    iget-object v4, v0, LmE;->Q:[LRD;

    add-int/lit8 v5, v15, 0x1

    aget-object v10, v4, v5

    iget-object v4, v11, LmE;->Q:[LRD;

    aget-object v4, v4, v5

    iget-object v13, v4, LRD;->f:LRD;

    const/4 v9, 0x5

    if-eqz v3, :cond_67

    if-eq v12, v0, :cond_66

    iget-object v4, v2, LRD;->i:LCX1;

    iget-object v3, v3, LRD;->i:LCX1;

    invoke-virtual {v2}, LRD;->e()I

    move-result v2

    invoke-virtual {v1, v4, v3, v2, v9}, LGO0;->e(LCX1;LCX1;II)V

    goto :goto_44

    :cond_66
    if-eqz v13, :cond_67

    move-object v4, v2

    iget-object v2, v4, LRD;->i:LCX1;

    iget-object v3, v3, LRD;->i:LCX1;

    invoke-virtual {v4}, LRD;->e()I

    move-result v4

    iget-object v6, v10, LRD;->i:LCX1;

    iget-object v7, v13, LRD;->i:LCX1;

    invoke-virtual {v10}, LRD;->e()I

    move-result v8

    const/high16 v5, 0x3f000000    # 0.5f

    invoke-virtual/range {v1 .. v9}, LGO0;->b(LCX1;LCX1;IFLCX1;LCX1;II)V

    :cond_67
    :goto_44
    if-eqz v13, :cond_68

    if-eq v12, v0, :cond_68

    iget-object v2, v10, LRD;->i:LCX1;

    iget-object v3, v13, LRD;->i:LCX1;

    invoke-virtual {v10}, LRD;->e()I

    move-result v4

    neg-int v4, v4

    invoke-virtual {v1, v2, v3, v4, v9}, LGO0;->e(LCX1;LCX1;II)V

    :cond_68
    :goto_45
    if-nez v26, :cond_69

    if-eqz v18, :cond_70

    :cond_69
    if-eqz v12, :cond_70

    if-eq v12, v0, :cond_70

    iget-object v2, v12, LmE;->Q:[LRD;

    aget-object v3, v2, v15

    if-nez v0, :cond_6a

    move-object v0, v12

    :cond_6a
    iget-object v4, v0, LmE;->Q:[LRD;

    add-int/lit8 v5, v15, 0x1

    aget-object v6, v4, v5

    iget-object v7, v3, LRD;->f:LRD;

    if-eqz v7, :cond_6b

    iget-object v7, v7, LRD;->i:LCX1;

    goto :goto_46

    :cond_6b
    move-object/from16 v7, v16

    :goto_46
    iget-object v8, v6, LRD;->f:LRD;

    if-eqz v8, :cond_6c

    iget-object v8, v8, LRD;->i:LCX1;

    goto :goto_47

    :cond_6c
    move-object/from16 v8, v16

    :goto_47
    if-eq v11, v0, :cond_6e

    iget-object v8, v11, LmE;->Q:[LRD;

    aget-object v8, v8, v5

    iget-object v8, v8, LRD;->f:LRD;

    if-eqz v8, :cond_6d

    iget-object v8, v8, LRD;->i:LCX1;

    move-object/from16 v16, v8

    :cond_6d
    move-object/from16 v8, v16

    :cond_6e
    if-ne v12, v0, :cond_6f

    aget-object v6, v2, v5

    :cond_6f
    if-eqz v7, :cond_70

    if-eqz v8, :cond_70

    move-object v0, v4

    invoke-virtual {v3}, LRD;->e()I

    move-result v4

    aget-object v0, v0, v5

    invoke-virtual {v0}, LRD;->e()I

    move-result v0

    iget-object v2, v3, LRD;->i:LCX1;

    iget-object v3, v6, LRD;->i:LCX1;

    const/4 v9, 0x5

    const/high16 v5, 0x3f000000    # 0.5f

    move-object v6, v7

    move-object v7, v3

    move-object v3, v6

    move-object v6, v8

    move v8, v0

    invoke-virtual/range {v1 .. v9}, LGO0;->b(LCX1;LCX1;IFLCX1;LCX1;II)V

    :cond_70
    :goto_48
    add-int/lit8 v2, v25, 0x1

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v10, p2

    move-object/from16 v14, v19

    move/from16 v13, v37

    goto/16 :goto_2

    :cond_71
    return-void
.end method

.method public static final l(Z)Ljava/lang/Boolean;
    .locals 0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public static final m(D)Ljava/lang/Double;
    .locals 1

    new-instance v0, Ljava/lang/Double;

    invoke-direct {v0, p0, p1}, Ljava/lang/Double;-><init>(D)V

    return-object v0
.end method

.method public static final n(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p0, LZW1;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    check-cast p0, LZW1;

    invoke-interface {p0}, LZW1;->c()LbX1;

    move-result-object v0

    sget-object v2, LY81;->g:LY81;

    if-eq v0, v2, :cond_0

    invoke-interface {p0}, LZW1;->c()LbX1;

    move-result-object v0

    sget-object v2, LU81;->l:LU81;

    if-eq v0, v2, :cond_0

    invoke-interface {p0}, LZW1;->c()LbX1;

    move-result-object v0

    sget-object v2, LeZ;->h:LeZ;

    if-ne v0, v2, :cond_5

    :cond_0
    invoke-interface {p0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {p0}, Lrh0;->n(Ljava/lang/Object;)Z

    move-result p0

    return p0

    :cond_2
    instance-of v0, p0, LGe0;

    if-eqz v0, :cond_3

    instance-of v0, p0, Ljava/io/Serializable;

    if-eqz v0, :cond_3

    return v1

    :cond_3
    move v0, v1

    :goto_0
    const/4 v2, 0x7

    if-ge v0, v2, :cond_5

    sget-object v2, Lrh0;->i:[Ljava/lang/Class;

    aget-object v2, v2, v0

    invoke-virtual {v2, p0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    :goto_1
    const/4 p0, 0x1

    return p0

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_5
    return v1
.end method

.method public static o(Landroid/content/Context;Ljava/lang/String;)I
    .locals 6

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v1

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, p1, v0, v1}, Landroid/content/Context;->checkPermission(Ljava/lang/String;II)I

    move-result v0

    const/4 v3, -0x1

    if-ne v0, v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Landroid/app/AppOpsManager;->permissionToOp(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_1

    goto/16 :goto_5

    :cond_1
    if-nez v2, :cond_4

    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/pm/PackageManager;->getPackagesForUid(I)[Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_3

    array-length v4, v2

    if-gtz v4, :cond_2

    goto :goto_0

    :cond_2
    aget-object v2, v2, v0

    goto :goto_1

    :cond_3
    :goto_0
    return v3

    :cond_4
    :goto_1
    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v3

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    const-class v5, Landroid/app/AppOpsManager;

    if-ne v3, v1, :cond_9

    invoke-static {v4, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1d

    if-lt v3, v4, :cond_8

    invoke-virtual {p0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/AppOpsManager;

    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    move-result v4

    const/4 v5, 0x1

    if-nez v3, :cond_5

    move v2, v5

    goto :goto_2

    :cond_5
    invoke-virtual {v3, p1, v4, v2}, Landroid/app/AppOpsManager;->checkOpNoThrow(Ljava/lang/String;ILjava/lang/String;)I

    move-result v2

    :goto_2
    if-eqz v2, :cond_6

    goto :goto_4

    :cond_6
    invoke-static {p0}, LIg;->j(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    if-nez v3, :cond_7

    goto :goto_3

    :cond_7
    invoke-virtual {v3, p1, v1, p0}, Landroid/app/AppOpsManager;->checkOpNoThrow(Ljava/lang/String;ILjava/lang/String;)I

    move-result v5

    :goto_3
    move v2, v5

    goto :goto_4

    :cond_8
    invoke-virtual {p0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/AppOpsManager;

    invoke-virtual {p0, p1, v2}, Landroid/app/AppOpsManager;->noteProxyOpNoThrow(Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    goto :goto_4

    :cond_9
    invoke-virtual {p0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/AppOpsManager;

    invoke-virtual {p0, p1, v2}, Landroid/app/AppOpsManager;->noteProxyOpNoThrow(Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    :goto_4
    if-nez v2, :cond_a

    :goto_5
    return v0

    :cond_a
    const/4 p0, -0x2

    return p0
.end method

.method public static final p(LiE1;FF)Z
    .locals 2

    iget v0, p0, LiE1;->a:F

    iget v1, p0, LiE1;->c:F

    cmpg-float v1, p1, v1

    if-gtz v1, :cond_0

    cmpg-float p1, v0, p1

    if-gtz p1, :cond_0

    iget p1, p0, LiE1;->b:F

    iget p0, p0, LiE1;->d:F

    cmpg-float p0, p2, p0

    if-gtz p0, :cond_0

    cmpg-float p0, p1, p2

    if-gtz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static q(Ljava/lang/String;Ljava/lang/UnsatisfiedLinkError;)LsX1;
    .locals 3

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ELF"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "Corrupted lib file detected"

    invoke-static {v0}, LpY0;->l(Ljava/lang/String;)V

    new-instance v0, LpX1;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p0, v1}, LsX1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const-string v0, "\\P{ASCII}+"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Library name is corrupted, contains non-ASCII characters "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "SoLoader"

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "Corrupted lib name detected"

    invoke-static {v0}, LpY0;->l(Ljava/lang/String;)V

    new-instance v0, LqX1;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "corrupted lib name: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p0, v1}, LsX1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    new-instance v0, LsX1;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p0, v1}, LsX1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    return-object v0
.end method

.method public static final r(LtH;)LxL1;
    .locals 7

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lrh0;->j:La91;

    invoke-virtual {p0, v0}, LtH;->a(LsH;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LHL1;

    if-eqz v0, :cond_9

    sget-object v1, Lrh0;->k:Le91;

    invoke-virtual {p0, v1}, LtH;->a(LsH;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Luo2;

    if-eqz v1, :cond_8

    sget-object v2, Lrh0;->l:Lf91;

    invoke-virtual {p0, v2}, LtH;->a(LsH;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Bundle;

    sget-object v3, Laz0;->e:Lwg1;

    invoke-virtual {p0, v3}, LtH;->a(LsH;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    if-eqz p0, :cond_7

    invoke-interface {v0}, LHL1;->getSavedStateRegistry()LEL1;

    move-result-object v0

    invoke-virtual {v0}, LEL1;->b()LDL1;

    move-result-object v0

    instance-of v3, v0, LAL1;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    check-cast v0, LAL1;

    goto :goto_0

    :cond_0
    move-object v0, v4

    :goto_0
    if-eqz v0, :cond_6

    invoke-static {v1}, Lrh0;->z(Luo2;)LBL1;

    move-result-object v1

    iget-object v1, v1, LBL1;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LxL1;

    if-nez v3, :cond_5

    invoke-virtual {v0}, LAL1;->b()V

    iget-object v3, v0, LAL1;->c:Landroid/os/Bundle;

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3, p0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v3, p0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v5

    if-nez v5, :cond_3

    const/4 v5, 0x0

    new-array v6, v5, [Lkotlin/Pair;

    invoke-static {v6, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [Lkotlin/Pair;

    invoke-static {v5}, Lfk0;->i([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object v5

    :cond_3
    invoke-virtual {v3, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    invoke-virtual {v3}, Landroid/os/BaseBundle;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_4

    iput-object v4, v0, LAL1;->c:Landroid/os/Bundle;

    :cond_4
    move-object v4, v5

    :goto_1
    invoke-static {v4, v2}, LGa2;->v(Landroid/os/Bundle;Landroid/os/Bundle;)LxL1;

    move-result-object v0

    invoke-interface {v1, p0, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0

    :cond_5
    return-object v3

    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "enableSavedStateHandles() wasn\'t called prior to createSavedStateHandle() call"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "CreationExtras must have a value by `VIEW_MODEL_KEY`"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final s(Ljava/io/File;)Z
    .locals 8

    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_3

    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    const/4 v2, 0x1

    if-eqz v0, :cond_3

    array-length v3, v0

    move v4, v1

    move v5, v2

    :goto_0
    if-ge v4, v3, :cond_4

    aget-object v6, v0, v4

    invoke-virtual {v6}, Ljava/io/File;->isDirectory()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-static {v6}, Lrh0;->s(Ljava/io/File;)Z

    move-result v6

    if-eqz v6, :cond_1

    if-eqz v5, :cond_1

    :goto_1
    move v5, v2

    goto :goto_2

    :cond_1
    move v5, v1

    goto :goto_2

    :cond_2
    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    move-result v6

    if-eqz v6, :cond_1

    if-eqz v5, :cond_1

    goto :goto_1

    :goto_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    move v5, v2

    :cond_4
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    move-result p0

    if-eqz p0, :cond_5

    if-eqz v5, :cond_5

    return v2

    :cond_5
    :goto_3
    return v1
.end method

.method public static final t(LHL1;)V
    .locals 3

    invoke-interface {p0}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    check-cast v0, LZN0;

    iget-object v0, v0, LZN0;->d:LFN0;

    sget-object v1, LFN0;->b:LFN0;

    if-eq v0, v1, :cond_1

    sget-object v1, LFN0;->c:LFN0;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Failed requirement."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    :goto_0
    invoke-interface {p0}, LHL1;->getSavedStateRegistry()LEL1;

    move-result-object v0

    invoke-virtual {v0}, LEL1;->b()LDL1;

    move-result-object v0

    if-nez v0, :cond_2

    new-instance v0, LAL1;

    invoke-interface {p0}, LHL1;->getSavedStateRegistry()LEL1;

    move-result-object v1

    move-object v2, p0

    check-cast v2, Luo2;

    invoke-direct {v0, v1, v2}, LAL1;-><init>(LEL1;Luo2;)V

    invoke-interface {p0}, LHL1;->getSavedStateRegistry()LEL1;

    move-result-object v1

    const-string v2, "androidx.lifecycle.internal.SavedStateHandlesProvider"

    invoke-virtual {v1, v2, v0}, LEL1;->c(Ljava/lang/String;LDL1;)V

    invoke-interface {p0}, LXN0;->getLifecycle()LHN0;

    move-result-object p0

    new-instance v1, LgE1;

    const/4 v2, 0x3

    invoke-direct {v1, v0, v2}, LgE1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p0, v1}, LHN0;->a(LWN0;)V

    :cond_2
    return-void
.end method

.method public static u(Landroid/view/inputmethod/HandwritingGesture;LjV0;)I
    .locals 2

    invoke-static {p0}, Lsj0;->s(Landroid/view/inputmethod/HandwritingGesture;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_0

    const/4 p0, 0x3

    return p0

    :cond_0
    new-instance v0, LBA;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LBA;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p1, v0}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p0, 0x5

    return p0
.end method

.method public static v(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)Landroid/view/View;
    .locals 2

    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p0

    const v0, 0x7f0d001e

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p0

    const-string v0, "inflate(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, 0x7f0a0060

    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Landroid/view/View;->setFocusable(Z)V

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt p1, v1, :cond_0

    invoke-static {v0}, LP2;->u(Landroid/widget/TextView;)V

    return-object p0

    :cond_0
    new-instance p1, LLB1;

    const/4 v1, 0x1

    invoke-direct {p1, v0, v1}, LLB1;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, p1}, Lxn2;->q(Landroid/view/View;LC2;)V

    return-object p0
.end method

.method public static final w(LTy0;)Ljava/util/ArrayList;
    .locals 5

    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LYT0;

    invoke-virtual {p0}, LYT0;->B0()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    invoke-static {p0}, Lrh0;->C(Landroidx/compose/ui/node/LayoutNode;)Z

    move-result v0

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object p0

    new-instance v1, Ljava/util/ArrayList;

    move-object v2, p0

    check-cast v2, LC31;

    iget-object v3, v2, LC31;->b:Ljava/lang/Object;

    check-cast v3, LX31;

    iget v3, v3, LX31;->c:I

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/util/Collection;->size()I

    move-result p0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, p0, :cond_1

    invoke-virtual {v2, v3}, LC31;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    if-eqz v0, :cond_0

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->m()Ljava/util/List;

    move-result-object v4

    goto :goto_1

    :cond_0
    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->n()Ljava/util/List;

    move-result-object v4

    :goto_1
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    return-object v1
.end method

.method public static synthetic x(LGH1;LyR;I)Ljava/util/Collection;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    sget-object p1, LyR;->m:LyR;

    :cond_0
    sget-object p2, LaZ0;->a:LU81;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p2, LC10;->v:LC10;

    invoke-interface {p0, p1, p2}, LGH1;->d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object p0

    return-object p0
.end method

.method public static final y(LXB;)I
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p0, LfC;

    iget-wide v0, p0, LfC;->T:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result p0

    return p0
.end method

.method public static final z(Luo2;)LBL1;
    .locals 3

    new-instance v0, LzL1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    instance-of v1, p0, Lxj0;

    if-eqz v1, :cond_0

    move-object v1, p0

    check-cast v1, Lxj0;

    invoke-interface {v1}, Lxj0;->getDefaultViewModelCreationExtras()LtH;

    move-result-object v1

    goto :goto_0

    :cond_0
    sget-object v1, LrH;->b:LrH;

    :goto_0
    const-string v2, "extras"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Luo2;->getViewModelStore()Lto2;

    move-result-object p0

    const-string v2, "store"

    invoke-static {p0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LRQ1;

    invoke-direct {v2, p0, v0, v1}, LRQ1;-><init>(Lto2;Lro2;LtH;)V

    const-class p0, LBL1;

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p0

    const-string v0, "androidx.lifecycle.internal.SavedStateHandlesVM"

    invoke-virtual {v2, v0, p0}, LRQ1;->g(Ljava/lang/String;LXD0;)Lno2;

    move-result-object p0

    check-cast p0, LBL1;

    return-object p0
.end method


# virtual methods
.method public abstract M()V
.end method
