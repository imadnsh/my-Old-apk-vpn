.class public abstract LeP0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LaP0;

.field public static final b:LcP0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LaP0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LeP0;->a:LaP0;

    new-instance v0, LcP0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LeP0;->b:LcP0;

    return-void
.end method


# virtual methods
.method public abstract a(JLjava/lang/Object;)V
.end method

.method public abstract b(Ljava/lang/Object;JLjava/lang/Object;)V
.end method

.method public abstract c(JLjava/lang/Object;)Ljava/util/List;
.end method
