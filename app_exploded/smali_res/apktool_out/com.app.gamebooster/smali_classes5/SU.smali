.class public final LSU;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LtL1;


# instance fields
.field public final synthetic a:LuL1;

.field public final b:LTU;


# direct methods
.method public constructor <init>(LuL1;LTU;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSU;->a:LuL1;

    iput-object p2, p0, LSU;->b:LTU;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lte0;)LsL1;
    .locals 1

    iget-object v0, p0, LSU;->a:LuL1;

    invoke-virtual {v0, p1, p2}, LuL1;->a(Ljava/lang/String;Lte0;)LsL1;

    move-result-object p1

    return-object p1
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LSU;->a:LuL1;

    invoke-virtual {v0, p1}, LuL1;->c(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final d()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LSU;->a:LuL1;

    invoke-virtual {v0}, LuL1;->d()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final e(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LSU;->a:LuL1;

    invoke-virtual {v0, p1}, LuL1;->e(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
