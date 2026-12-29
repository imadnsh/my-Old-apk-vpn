.class public final Ld82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LdO1;


# instance fields
.field public final synthetic a:LdO1;

.field public final b:LrR;

.field public final c:LrR;


# direct methods
.method public constructor <init>(LdO1;Le82;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld82;->a:LdO1;

    new-instance p1, Lc82;

    const/4 v0, 0x0

    invoke-direct {p1, p2, v0}, Lc82;-><init>(Le82;I)V

    invoke-static {p1}, Lje0;->t(Lte0;)LrR;

    move-result-object p1

    iput-object p1, p0, Ld82;->b:LrR;

    new-instance p1, Lc82;

    const/4 v0, 0x1

    invoke-direct {p1, p2, v0}, Lc82;-><init>(Le82;I)V

    invoke-static {p1}, Lje0;->t(Lte0;)LrR;

    move-result-object p1

    iput-object p1, p0, Ld82;->c:LrR;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Ld82;->a:LdO1;

    invoke-interface {v0}, LdO1;->a()Z

    move-result v0

    return v0
.end method

.method public final b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Ld82;->a:LdO1;

    invoke-interface {v0, p1, p2, p3}, LdO1;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, Ld82;->c:LrR;

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, Ld82;->b:LrR;

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final e(F)F
    .locals 1

    iget-object v0, p0, Ld82;->a:LdO1;

    invoke-interface {v0, p1}, LdO1;->e(F)F

    move-result p1

    return p1
.end method
