.class public LNY1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqf2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LNY1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final create(LTi0;LRg2;)Lpf2;
    .locals 0

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object p1

    const-class p2, Ljava/sql/Date;

    if-ne p1, p2, :cond_0

    new-instance p1, LNY1;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, LNY1;-><init>(I)V

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method
