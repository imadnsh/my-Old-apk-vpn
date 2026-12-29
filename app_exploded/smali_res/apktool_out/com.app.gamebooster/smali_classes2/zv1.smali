.class public final Lzv1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LEo0;
.implements LFo0;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final b(LyF;)Ljava/lang/Object;
    .locals 2

    new-instance p1, LDo0;

    const/4 v0, 0x0

    sget-object v1, LK22;->ERROR:LK22;

    invoke-direct {p1, v0, v1}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p1
.end method
