.class public final LXn2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/Map;


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lmo2;->d(Ljava/lang/Class;)Ljava/util/Map;

    move-result-object p1

    const-string v0, "getNativePropSettersForViewManagerClass(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LXn2;->a:Ljava/util/Map;

    return-void
.end method
