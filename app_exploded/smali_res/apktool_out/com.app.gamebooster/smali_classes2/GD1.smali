.class public final synthetic LGD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(FLjava/lang/String;I)V
    .locals 0

    .line 1
    const/4 p3, 0x2

    iput p3, p0, LGD1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LGD1;->b:F

    iput-object p2, p0, LGD1;->c:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(FLjava/lang/String;IB)V
    .locals 0

    .line 2
    iput p3, p0, LGD1;->a:I

    iput p1, p0, LGD1;->b:F

    iput-object p2, p0, LGD1;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LGD1;->a:I

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget v0, p0, LGD1;->b:F

    iget-object v1, p0, LGD1;->c:Ljava/lang/String;

    invoke-static {v0, v1, p1, p2}, LLD1;->a(FLjava/lang/String;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    and-int/2addr p2, v3

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_1

    iget p2, p0, LGD1;->b:F

    iget-object v0, p0, LGD1;->c:Ljava/lang/String;

    invoke-static {p2, v0, p1, v2}, LLD1;->a(FLjava/lang/String;LXB;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LfC;->R()V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_2

    move v0, v3

    goto :goto_2

    :cond_2
    move v0, v2

    :goto_2
    and-int/2addr p2, v3

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_3

    iget p2, p0, LGD1;->b:F

    iget-object v0, p0, LGD1;->c:Ljava/lang/String;

    invoke-static {p2, v0, p1, v2}, LLD1;->a(FLjava/lang/String;LXB;I)V

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, LfC;->R()V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
