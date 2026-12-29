.class public final LRi0;
.super Lpf2;
.source "SourceFile"


# static fields
.field public static final c:LDc1;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LRi0;

    const/4 v1, 0x3

    sget-object v2, Lfc2;->b:Lcc2;

    invoke-direct {v0, v2, v1}, LRi0;-><init>(Ljava/lang/Object;I)V

    new-instance v1, LDc1;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LDc1;-><init>(Ljava/lang/Object;I)V

    sput-object v1, LRi0;->c:LDc1;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LRi0;->a:I

    iput-object p1, p0, LRi0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final read(LpC0;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LRi0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, LpC0;->peek()LtC0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x5

    if-eq v1, v2, :cond_1

    const/4 v2, 0x6

    if-eq v1, v2, :cond_1

    const/16 v2, 0x8

    if-ne v1, v2, :cond_0

    invoke-virtual {p1}, LpC0;->nextNull()V

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/google/gson/JsonSyntaxException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Expecting number, got: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "; at path "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, LpC0;->getPath()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget-object v0, p0, LRi0;->b:Ljava/lang/Object;

    check-cast v0, Lfc2;

    invoke-virtual {v0, p1}, Lfc2;->a(LpC0;)Ljava/lang/Number;

    move-result-object p1

    :goto_0
    return-object p1

    :pswitch_0
    invoke-virtual {p1}, LpC0;->peek()LtC0;

    move-result-object v0

    sget-object v1, LtC0;->i:LtC0;

    if-ne v0, v1, :cond_2

    invoke-virtual {p1}, LpC0;->nextNull()V

    const/4 p1, 0x0

    goto :goto_1

    :cond_2
    iget-object v0, p0, LRi0;->b:Ljava/lang/Object;

    check-cast v0, Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    :goto_1
    return-object p1

    :pswitch_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, LpC0;->beginArray()V

    :goto_2
    invoke-virtual {p1}, LpC0;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, p0, LRi0;->b:Ljava/lang/Object;

    check-cast v1, Lpf2;

    invoke-virtual {v1, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    invoke-virtual {p1}, LpC0;->endArray()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p1

    new-instance v1, Ljava/util/concurrent/atomic/AtomicLongArray;

    invoke-direct {v1, p1}, Ljava/util/concurrent/atomic/AtomicLongArray;-><init>(I)V

    const/4 v2, 0x0

    :goto_3
    if-ge v2, p1, :cond_4

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    invoke-virtual {v1, v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicLongArray;->set(IJ)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_4
    return-object v1

    :pswitch_2
    iget-object v0, p0, LRi0;->b:Ljava/lang/Object;

    check-cast v0, Lpf2;

    invoke-virtual {v0, p1}, Lpf2;->read(LpC0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final write(LHC0;Ljava/lang/Object;)V
    .locals 5

    iget v0, p0, LRi0;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p1, p2}, LHC0;->M(Ljava/lang/Number;)V

    return-void

    :pswitch_0
    if-nez p2, :cond_0

    invoke-virtual {p1}, LHC0;->i()LHC0;

    goto :goto_0

    :cond_0
    iget-object v0, p0, LRi0;->b:Ljava/lang/Object;

    check-cast v0, Lpf2;

    invoke-virtual {v0, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    :goto_0
    return-void

    :pswitch_1
    check-cast p2, Ljava/util/concurrent/atomic/AtomicLongArray;

    invoke-virtual {p1}, LHC0;->beginArray()V

    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLongArray;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_1
    if-ge v1, v0, :cond_1

    iget-object v2, p0, LRi0;->b:Ljava/lang/Object;

    check-cast v2, Lpf2;

    invoke-virtual {p2, v1}, Ljava/util/concurrent/atomic/AtomicLongArray;->get(I)J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v2, p1, v3}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LHC0;->endArray()V

    return-void

    :pswitch_2
    check-cast p2, Ljava/util/concurrent/atomic/AtomicLong;

    iget-object v0, p0, LRi0;->b:Ljava/lang/Object;

    check-cast v0, Lpf2;

    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lpf2;->write(LHC0;Ljava/lang/Object;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
