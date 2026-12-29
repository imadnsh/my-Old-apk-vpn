.class public final LsD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LmT1;
.implements Ly90;
.implements Lnf0;


# instance fields
.field public final synthetic a:LpT1;


# direct methods
.method public constructor <init>(LpT1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LsD1;->a:LpT1;

    return-void
.end method


# virtual methods
.method public final a(LHG;ILcr;)Ly90;
    .locals 0

    invoke-static {p0, p1, p2, p3}, LU51;->s(LmT1;LHG;ILcr;)Ly90;

    move-result-object p1

    return-object p1
.end method

.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LsD1;->a:LpT1;

    invoke-virtual {v0, p1, p2}, LpT1;->collect(LA90;LyF;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method
