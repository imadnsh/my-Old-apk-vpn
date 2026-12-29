.class public final LdD1;
.super Lb02;
.source "SourceFile"


# instance fields
.field public final b:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;I)V
    .locals 1

    const-string v0, "readException"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p2}, Lb02;-><init>(I)V

    iput-object p1, p0, LdD1;->b:Ljava/lang/Throwable;

    return-void
.end method
