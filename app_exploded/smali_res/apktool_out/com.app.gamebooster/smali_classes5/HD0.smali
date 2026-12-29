.class public final LHD0;
.super LKD0;
.source "SourceFile"


# instance fields
.field public final i:LKD0;


# direct methods
.method public constructor <init>(LKD0;)V
    .locals 1

    const-string v0, "elementType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHD0;->i:LKD0;

    return-void
.end method
