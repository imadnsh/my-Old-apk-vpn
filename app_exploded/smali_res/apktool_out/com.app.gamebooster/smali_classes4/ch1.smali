.class public final Lch1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lbo0;


# instance fields
.field public final a:LCo0;


# direct methods
.method public constructor <init>(LCo0;)V
    .locals 1

    const-string v0, "preferences"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lch1;->a:LCo0;

    return-void
.end method
