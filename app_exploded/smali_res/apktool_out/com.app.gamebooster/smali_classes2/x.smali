.class public final synthetic Lx;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Supplier;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lx;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lx;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x5

    const/4 v3, 0x1

    const/4 v4, 0x2

    const/4 v5, 0x0

    packed-switch v0, :pswitch_data_0

    new-instance v0, LOa2;

    invoke-direct {v0, v5}, LA;-><init>(I)V

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v0, LOa2;->d:Ljava/lang/Integer;

    iput-object v1, v0, LOa2;->e:Ljava/lang/Long;

    new-instance v1, LWa2;

    invoke-direct {v1, v0}, LWa2;-><init>(LOa2;)V

    return-object v1

    :pswitch_0
    new-instance v0, LOa2;

    invoke-direct {v0, v5}, LA;-><init>(I)V

    new-instance v1, LxZ1;

    invoke-direct {v1, v4}, LxZ1;-><init>(I)V

    iput-object v1, v0, LA;->b:Ljava/lang/Object;

    new-instance v1, LWa2;

    invoke-direct {v1, v0}, LWa2;-><init>(LOa2;)V

    return-object v1

    :pswitch_1
    new-instance v0, LWa2;

    new-instance v1, LOa2;

    invoke-direct {v1, v5}, LA;-><init>(I)V

    invoke-direct {v0, v1}, LWa2;-><init>(LOa2;)V

    return-object v0

    :pswitch_2
    sget v0, LYL;->j:I

    new-instance v0, LXL;

    invoke-direct {v0}, LG;-><init>()V

    new-instance v1, Lfy1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LG;->c:Ljava/lang/Object;

    new-instance v1, LYL;

    invoke-direct {v1, v0, v5}, LYL;-><init>(LXL;B)V

    return-object v1

    :pswitch_3
    sget v0, LYL;->j:I

    new-instance v0, LXL;

    invoke-direct {v0}, LG;-><init>()V

    new-instance v1, LiP;

    invoke-direct {v1, v3}, LiP;-><init>(I)V

    iput-object v1, v0, LG;->c:Ljava/lang/Object;

    new-instance v1, LYL;

    invoke-direct {v1, v0, v5}, LYL;-><init>(LXL;B)V

    return-object v1

    :pswitch_4
    sget v0, LYL;->j:I

    new-instance v0, LXL;

    invoke-direct {v0}, LG;-><init>()V

    new-instance v1, LiP;

    invoke-direct {v1, v4}, LiP;-><init>(I)V

    iput-object v1, v0, LG;->c:Ljava/lang/Object;

    new-instance v1, LYL;

    invoke-direct {v1, v0, v5}, LYL;-><init>(LXL;B)V

    return-object v1

    :pswitch_5
    new-instance v0, LYL;

    new-instance v1, LXL;

    invoke-direct {v1}, LG;-><init>()V

    invoke-direct {v0, v1, v5}, LYL;-><init>(LXL;B)V

    return-object v0

    :pswitch_6
    new-instance v0, Lp41;

    const/4 v1, 0x6

    const-string v2, "SHA-1"

    invoke-direct {v0, v1, v2}, Lp41;-><init>(ILjava/lang/String;)V

    return-object v0

    :pswitch_7
    new-instance v0, Ley1;

    new-instance v1, Ldy1;

    invoke-direct {v1, v5}, LA;-><init>(I)V

    invoke-direct {v0, v2, v1}, LE;-><init>(ILA;)V

    return-object v0

    :pswitch_8
    new-instance v0, Lp41;

    const/4 v1, 0x4

    const-string v2, "MD5"

    invoke-direct {v0, v1, v2}, Lp41;-><init>(ILjava/lang/String;)V

    return-object v0

    :pswitch_9
    sget v0, LYL;->j:I

    new-instance v0, LXL;

    invoke-direct {v0}, LG;-><init>()V

    new-instance v1, Lfy1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LG;->c:Ljava/lang/Object;

    new-instance v1, LYL;

    invoke-direct {v1, v0}, LYL;-><init>(LXL;)V

    return-object v1

    :pswitch_a
    sget v0, LYL;->j:I

    new-instance v0, LXL;

    invoke-direct {v0}, LG;-><init>()V

    new-instance v1, LiP;

    invoke-direct {v1, v3}, LiP;-><init>(I)V

    iput-object v1, v0, LG;->c:Ljava/lang/Object;

    new-instance v1, LYL;

    invoke-direct {v1, v0}, LYL;-><init>(LXL;)V

    return-object v1

    :pswitch_b
    new-instance v0, Ldy1;

    invoke-direct {v0, v5}, LA;-><init>(I)V

    new-instance v1, LxZ1;

    invoke-direct {v1, v4}, LxZ1;-><init>(I)V

    iput-object v1, v0, LA;->b:Ljava/lang/Object;

    new-instance v1, Ley1;

    invoke-direct {v1, v2, v0}, LE;-><init>(ILA;)V

    return-object v1

    :pswitch_c
    sget v0, LYL;->j:I

    new-instance v0, LXL;

    invoke-direct {v0}, LG;-><init>()V

    new-instance v1, LiP;

    invoke-direct {v1, v4}, LiP;-><init>(I)V

    iput-object v1, v0, LG;->c:Ljava/lang/Object;

    new-instance v1, LYL;

    invoke-direct {v1, v0}, LYL;-><init>(LXL;)V

    return-object v1

    :pswitch_d
    new-instance v0, LYL;

    new-instance v1, LXL;

    invoke-direct {v1}, LG;-><init>()V

    invoke-direct {v0, v1}, LYL;-><init>(LXL;)V

    return-object v0

    :pswitch_e
    sget v0, LYL;->j:I

    new-instance v0, LXL;

    invoke-direct {v0}, LG;-><init>()V

    new-instance v1, Lfy1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LG;->c:Ljava/lang/Object;

    new-instance v1, LYL;

    invoke-direct {v1, v4, v0}, LYL;-><init>(ILG;)V

    return-object v1

    :pswitch_f
    sget v0, LYL;->j:I

    new-instance v0, LXL;

    invoke-direct {v0}, LG;-><init>()V

    new-instance v1, LiP;

    invoke-direct {v1, v3}, LiP;-><init>(I)V

    iput-object v1, v0, LG;->c:Ljava/lang/Object;

    new-instance v1, LYL;

    invoke-direct {v1, v4, v0}, LYL;-><init>(ILG;)V

    return-object v1

    :pswitch_10
    new-instance v0, LQT1;

    invoke-direct {v0, v3}, LQT1;-><init>(I)V

    return-object v0

    :pswitch_11
    new-instance v0, LQT1;

    invoke-direct {v0, v5}, LQT1;-><init>(I)V

    return-object v0

    :pswitch_12
    new-instance v0, Lvr1;

    new-instance v1, Lur1;

    invoke-direct {v1, v5}, LA;-><init>(I)V

    invoke-direct {v0, v2, v1, v3}, Lvr1;-><init>(ILy;I)V

    return-object v0

    :pswitch_13
    new-instance v0, Lvr1;

    new-instance v1, Lur1;

    invoke-direct {v1, v5}, LA;-><init>(I)V

    invoke-direct {v0, v2, v1, v5}, Lvr1;-><init>(ILy;I)V

    return-object v0

    :pswitch_14
    sget v0, LYL;->j:I

    new-instance v0, LXL;

    invoke-direct {v0}, LG;-><init>()V

    new-instance v1, LiP;

    invoke-direct {v1, v4}, LiP;-><init>(I)V

    iput-object v1, v0, LG;->c:Ljava/lang/Object;

    new-instance v1, LYL;

    invoke-direct {v1, v4, v0}, LYL;-><init>(ILG;)V

    return-object v1

    :pswitch_15
    new-instance v0, LOa2;

    invoke-direct {v0, v5}, LA;-><init>(I)V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v0, LOa2;->d:Ljava/lang/Integer;

    iput-object v1, v0, LOa2;->e:Ljava/lang/Long;

    new-instance v1, LWa2;

    invoke-direct {v1, v0}, LWa2;-><init>(LOa2;)V

    return-object v1

    :pswitch_16
    new-instance v0, LYL;

    new-instance v1, LXL;

    invoke-direct {v1}, LG;-><init>()V

    invoke-direct {v0, v4, v1}, LYL;-><init>(ILG;)V

    return-object v0

    :pswitch_17
    invoke-static {}, Ljava/time/Instant;->now()Ljava/time/Instant;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
