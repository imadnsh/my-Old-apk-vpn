.class public final LVr;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LV01;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LVr;->a:I

    iput-object p1, p0, LVr;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Z
    .locals 1

    iget v0, p0, LVr;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/io/File;

    const/4 p1, 0x1

    return p1

    :pswitch_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "data:image"

    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p1

    return p1

    :pswitch_1
    check-cast p1, [B

    const/4 p1, 0x1

    return p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Ljava/lang/Object;IILBg1;)LU01;
    .locals 2

    iget p2, p0, LVr;->a:I

    packed-switch p2, :pswitch_data_0

    check-cast p1, Ljava/io/File;

    new-instance p2, LU01;

    new-instance p3, LTc1;

    invoke-direct {p3, p1}, LTc1;-><init>(Ljava/lang/Object;)V

    new-instance p4, LIK;

    iget-object v0, p0, LVr;->b:Ljava/lang/Object;

    check-cast v0, Lb70;

    const/4 v1, 0x1

    invoke-direct {p4, p1, v0, v1}, LIK;-><init>(Ljava/lang/Comparable;Ljava/lang/Object;I)V

    invoke-direct {p2, p3, p4}, LU01;-><init>(LKF0;LyJ;)V

    return-object p2

    :pswitch_0
    new-instance p2, LU01;

    new-instance p3, LTc1;

    invoke-direct {p3, p1}, LTc1;-><init>(Ljava/lang/Object;)V

    new-instance p4, LIK;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LVr;->b:Ljava/lang/Object;

    check-cast v0, LwN;

    const/4 v1, 0x0

    invoke-direct {p4, p1, v0, v1}, LIK;-><init>(Ljava/lang/Comparable;Ljava/lang/Object;I)V

    invoke-direct {p2, p3, p4}, LU01;-><init>(LKF0;LyJ;)V

    return-object p2

    :pswitch_1
    check-cast p1, [B

    new-instance p2, LU01;

    new-instance p3, LTc1;

    invoke-direct {p3, p1}, LTc1;-><init>(Ljava/lang/Object;)V

    new-instance p4, LHY0;

    iget-object v0, p0, LVr;->b:Ljava/lang/Object;

    check-cast v0, LUr;

    const/4 v1, 0x1

    invoke-direct {p4, v1, p1, v0}, LHY0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {p2, p3, p4}, LU01;-><init>(LKF0;LyJ;)V

    return-object p2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
