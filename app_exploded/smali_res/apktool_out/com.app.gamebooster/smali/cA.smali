.class public final LcA;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LcA;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LcA;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LcA;->a:LcA;

    return-void
.end method


# virtual methods
.method public final a()Lfh0;
    .locals 2

    new-instance v0, LUj0;

    sget-object v1, LKT;->a:LKT;

    invoke-direct {v0, v1}, LUj0;-><init>(LNT;)V

    return-object v0
.end method
