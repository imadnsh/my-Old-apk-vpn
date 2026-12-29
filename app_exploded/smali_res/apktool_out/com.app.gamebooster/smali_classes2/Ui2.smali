.class public final LUi2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LV01;


# static fields
.field public static final b:LUi2;


# instance fields
.field public final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LUi2;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LUi2;-><init>(I)V

    sput-object v0, LUi2;->b:LUi2;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LUi2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Z
    .locals 1

    iget v0, p0, LUi2;->a:I

    packed-switch v0, :pswitch_data_0

    const/4 p1, 0x0

    return p1

    :pswitch_0
    check-cast p1, Ljava/io/File;

    const/4 p1, 0x1

    return p1

    :pswitch_1
    const/4 p1, 0x1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Ljava/lang/Object;IILBg1;)LU01;
    .locals 1

    iget p2, p0, LUi2;->a:I

    packed-switch p2, :pswitch_data_0

    const/4 p1, 0x0

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/io/File;

    new-instance p2, LU01;

    new-instance p3, LTc1;

    invoke-direct {p3, p1}, LTc1;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lcs;

    const/4 v0, 0x0

    invoke-direct {p4, p1, v0}, Lcs;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p2, p3, p4}, LU01;-><init>(LKF0;LyJ;)V

    return-object p2

    :pswitch_1
    new-instance p2, LU01;

    new-instance p3, LTc1;

    invoke-direct {p3, p1}, LTc1;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lcs;

    const/4 v0, 0x1

    invoke-direct {p4, p1, v0}, Lcs;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p2, p3, p4}, LU01;-><init>(LKF0;LyJ;)V

    return-object p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
