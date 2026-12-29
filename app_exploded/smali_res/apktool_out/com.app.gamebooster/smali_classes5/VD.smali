.class public abstract LVD;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LjE;


# direct methods
.method public constructor <init>(LjE;)V
    .locals 1

    const-string v0, "tracker"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVD;->a:LjE;

    return-void
.end method


# virtual methods
.method public abstract a()I
.end method

.method public abstract b(Lpv2;)Z
.end method

.method public abstract c(Ljava/lang/Object;)Z
.end method
