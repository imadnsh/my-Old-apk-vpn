.class public LHN;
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

    move-result-object p1

    const-class p2, Ljava/util/Date;

    if-ne p1, p2, :cond_0

    new-instance p1, LKN;

    sget-object p2, LJN;->b:LIN;

    const/4 v0, 0x2

    invoke-direct {p1, p2, v0, v0}, LKN;-><init>(LJN;II)V

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY"

    return-object v0
.end method
