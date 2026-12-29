.class public final Lcom/ironsource/s1$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/s1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/s1$a$a;,
        Lcom/ironsource/s1$a$b;
    }
.end annotation


# static fields
.field public static final a:Lcom/ironsource/s1$a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/s1$a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/s1$a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final a()Lcom/ironsource/s1;
    .locals 1

    .line 1
    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v0}, Lcom/ironsource/s1$a$a;->a()Lcom/ironsource/s1;

    move-result-object v0

    return-object v0
.end method

.method public static final a(Lcom/ironsource/v1$j;Lcom/ironsource/v1$k;)Lcom/ironsource/s1;
    .locals 1

    .line 4
    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v0, p0, p1}, Lcom/ironsource/s1$a$a;->a(Lcom/ironsource/v1$j;Lcom/ironsource/v1$k;)Lcom/ironsource/s1;

    move-result-object p0

    return-object p0
.end method

.method public static final a(Z)Lcom/ironsource/s1;
    .locals 1

    .line 3
    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v0, p0}, Lcom/ironsource/s1$a$a;->a(Z)Lcom/ironsource/s1;

    move-result-object p0

    return-object p0
.end method

.method public static final varargs a([Lcom/ironsource/w1;)Lcom/ironsource/s1;
    .locals 1

    .line 2
    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v0, p0}, Lcom/ironsource/s1$a$a;->a([Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object p0

    return-object p0
.end method

.method public static final varargs b([Lcom/ironsource/w1;)Lcom/ironsource/s1;
    .locals 1

    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v0, p0}, Lcom/ironsource/s1$a$a;->b([Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object p0

    return-object p0
.end method

.method public static final varargs c([Lcom/ironsource/w1;)Lcom/ironsource/s1;
    .locals 1

    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v0, p0}, Lcom/ironsource/s1$a$a;->c([Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object p0

    return-object p0
.end method

.method public static final varargs d([Lcom/ironsource/w1;)Lcom/ironsource/s1;
    .locals 1

    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v0, p0}, Lcom/ironsource/s1$a$a;->d([Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object p0

    return-object p0
.end method

.method public static final varargs e([Lcom/ironsource/w1;)Lcom/ironsource/s1;
    .locals 1

    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v0, p0}, Lcom/ironsource/s1$a$a;->e([Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object p0

    return-object p0
.end method

.method public static final varargs f([Lcom/ironsource/w1;)Lcom/ironsource/s1;
    .locals 1

    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v0, p0}, Lcom/ironsource/s1$a$a;->f([Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object p0

    return-object p0
.end method
