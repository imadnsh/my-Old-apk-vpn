.class public final Lyb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# static fields
.field public static final j:Lyb2;

.field public static final k:Lyb2;

.field public static final l:Lyb2;

.field public static final m:Lyb2;

.field public static final n:Lyb2;


# instance fields
.field public final synthetic i:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Lyb2;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lyb2;-><init>(II)V

    sput-object v0, Lyb2;->j:Lyb2;

    new-instance v0, Lyb2;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lyb2;-><init>(II)V

    sput-object v0, Lyb2;->k:Lyb2;

    new-instance v0, Lyb2;

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lyb2;-><init>(II)V

    sput-object v0, Lyb2;->l:Lyb2;

    new-instance v0, Lyb2;

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lyb2;-><init>(II)V

    sput-object v0, Lyb2;->m:Lyb2;

    new-instance v0, Lyb2;

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lyb2;-><init>(II)V

    sput-object v0, Lyb2;->n:Lyb2;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    const/4 p1, 0x5

    iput p1, p0, Lyb2;->i:I

    const/4 p1, 0x2

    .line 1
    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    .line 2
    iput p2, p0, Lyb2;->i:I

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lyb2;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    const/4 p2, 0x1

    invoke-static {p1, p2}, LK8;->h(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p2, Leh0;

    instance-of v0, p2, LUj0;

    if-eqz v0, :cond_0

    move-object p1, p2

    :cond_0
    return-object p1

    :pswitch_1
    check-cast p2, Leh0;

    instance-of v0, p2, LXs2;

    if-eqz v0, :cond_1

    move-object p1, p2

    :cond_1
    return-object p1

    :pswitch_2
    check-cast p2, Leh0;

    return-object p1

    :pswitch_3
    check-cast p2, Leh0;

    instance-of v0, p2, LP3;

    if-eqz v0, :cond_2

    move-object p1, p2

    :cond_2
    return-object p1

    :pswitch_4
    check-cast p1, LLL1;

    check-cast p2, Lzb2;

    invoke-virtual {p2}, Lzb2;->h()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget-object v0, p2, Lzb2;->e:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-boolean p2, p2, Lzb2;->a:Z

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    filled-new-array {p1, v0, p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
