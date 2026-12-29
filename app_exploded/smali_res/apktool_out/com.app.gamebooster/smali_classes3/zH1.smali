.class public final LzH1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LUo0;


# instance fields
.field public final a:LWl0;

.field public b:Z

.field public c:Z

.field public final d:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(LWl0;)V
    .locals 1

    const-string v0, "_application"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LzH1;->a:LWl0;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LzH1;->d:Ljava/util/HashMap;

    return-void
.end method
