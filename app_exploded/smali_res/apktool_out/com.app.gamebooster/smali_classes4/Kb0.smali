.class public abstract LKb0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LhL1;

.field public static final b:LHS;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LhL1;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LhL1;-><init>(I)V

    sput-object v0, LKb0;->a:LhL1;

    new-instance v0, LHS;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LHS;-><init>(I)V

    sput-object v0, LKb0;->b:LHS;

    return-void
.end method
