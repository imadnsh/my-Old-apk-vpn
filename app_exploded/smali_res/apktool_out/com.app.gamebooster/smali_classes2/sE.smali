.class public final LsE;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Ljava/lang/String;


# instance fields
.field public final a:LCy;

.field public final b:I

.field public final c:Lr11;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ConstraintsCmdHandler"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LsE;->d:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LCy;ILB42;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LsE;->a:LCy;

    iput p3, p0, LsE;->b:I

    iget-object p1, p4, LB42;->e:LZu2;

    iget-object p1, p1, LZu2;->j:Ljd2;

    new-instance p2, Lr11;

    invoke-direct {p2, p1}, Lr11;-><init>(Ljd2;)V

    iput-object p2, p0, LsE;->c:Lr11;

    return-void
.end method
