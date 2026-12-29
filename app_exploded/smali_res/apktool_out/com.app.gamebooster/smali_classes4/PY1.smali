.class public LPY1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqf2;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final create(LTi0;LRg2;)Lpf2;
    .locals 1

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object p2

    const-class v0, Ljava/sql/Timestamp;

    if-ne p2, v0, :cond_0

    const-class p2, Ljava/util/Date;

    invoke-virtual {p1, p2}, LTi0;->g(Ljava/lang/Class;)Lpf2;

    move-result-object p1

    new-instance p2, LQY1;

    invoke-direct {p2, p1}, LQY1;-><init>(Lpf2;)V

    return-object p2

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method
